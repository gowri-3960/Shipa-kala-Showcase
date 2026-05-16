package com.shilpakala.showcase.repository

import android.content.Context
import android.net.Uri
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.shilpakala.showcase.models.HeritageStyle
import com.shilpakala.showcase.models.Sculpture
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SculptureRepository(private val appContext: Context) {

    private val gson = Gson()

    // ✅ ADD THIS (connects user storage)
    private val userStore = UserSculptureStore(appContext)

    @Volatile
    private var cache: List<Sculpture>? = null

    /** Loads ALL sculptures (default + user-added) */
    suspend fun loadAll(): List<Sculpture> = withContext(Dispatchers.IO) {
        val defaultList = loadDefault()

        // ✅ merge user data
        val userList = userStore.loadAll()

        // user items first (newest), then default
        userList + defaultList
    }

    /** Load only bundled JSON (internal use) */
    private suspend fun loadDefault(): List<Sculpture> = withContext(Dispatchers.IO) {
        cache?.let { return@withContext it }

        val json = appContext.assets.open("sculptures.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<Sculpture>>() {}.type
        val list: List<Sculpture> = gson.fromJson(json, type)
        cache = list
        list
    }

    /** Find a sculpture (checks user + default) */
    suspend fun findById(id: String): Sculpture? =
        loadAll().firstOrNull { it.id == id }

    // ✅ ADD THIS FUNCTION (fixes your error)
    suspend fun addUserSculpture(
        title: String,
        description: String,
        artist: String,
        region: String,
        material: String,
        style: String,
        heightCm: Int,
        price: Double?,
        currency: String,
        sourceImage: Uri
    ) = userStore.add(
        title = title,
        description = description,
        artist = artist,
        region = region,
        material = material,
        style = style,
        heightCm = heightCm,
        price = price,
        currency = currency,
        sourceImage = sourceImage
    )

    // ✅ (Optional but useful)
    suspend fun deleteUserSculpture(id: String): Boolean {
        return userStore.remove(id)
    }

    /** Static heritage content */
    fun heritageStyles(): List<HeritageStyle> = listOf(
        HeritageStyle(
            name = "Hoysala",
            era = "11th – 14th century CE",
            origin = "Karnataka — Belur, Halebidu, Somanathapura",
            description = "Recognised by intricate, jewel-like detailing carved into soft soapstone.",
            imageUrl = "https://images.unsplash.com/photo-1582482950605-bdf6df0bd8b3?w=1200"
        ),
        HeritageStyle(
            name = "Chola",
            era = "9th – 13th century CE",
            origin = "Tamil Nadu — Thanjavur",
            description = "Known for serene, balanced and monumental forms.",
            imageUrl = "https://images.unsplash.com/photo-1567608198346-0bb7b6c2d4c5?w=1200"
        ),
        HeritageStyle(
            name = "Pallava",
            era = "6th – 9th century CE",
            origin = "Mahabalipuram",
            description = "Pioneers of rock-cut architecture.",
            imageUrl = "https://images.unsplash.com/photo-1588416936097-41850ab3d86d?w=1200"
        ),
        HeritageStyle(
            name = "Shivarapatna Tradition",
            era = "Living tradition",
            origin = "Kolar district, Karnataka",
            description = "A living stone carving tradition passed through generations.",
            imageUrl = "https://images.unsplash.com/photo-1578926375605-eaf7559b1458?w=1200"
        )
    )
}