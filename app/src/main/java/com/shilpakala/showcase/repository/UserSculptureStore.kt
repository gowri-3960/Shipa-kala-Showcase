package com.shilpakala.showcase.repository

import android.content.Context
import android.net.Uri
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.shilpakala.showcase.models.Sculpture
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

/**
 * Persists user-uploaded sculptures.
 *
 * Storage layout (inside the app's private internal storage):
 *   filesDir/
 *     user_sculptures.json     ← serialized List<Sculpture>
 *     uploads/<uuid>.jpg       ← copied user photos
 *
 * The full file path of each saved photo (prefixed with file://) is written
 * back into [Sculpture.imageUrl] so Glide loads it transparently in the
 * existing gallery / detail screens — no change required downstream.
 */
class UserSculptureStore(private val appContext: Context) {

    private val gson = Gson()
    private val jsonFile: File by lazy { File(appContext.filesDir, FILE_NAME) }
    private val uploadsDir: File by lazy {
        File(appContext.filesDir, UPLOADS_DIR).apply { if (!exists()) mkdirs() }
    }

    /** Returns all user-added sculptures, newest first. */
    suspend fun loadAll(): List<Sculpture> = withContext(Dispatchers.IO) {
        if (!jsonFile.exists()) return@withContext emptyList()
        try {
            val text = jsonFile.readText()
            if (text.isBlank()) return@withContext emptyList()
            val type = object : TypeToken<List<Sculpture>>() {}.type
            val list: List<Sculpture> = gson.fromJson(text, type) ?: emptyList()
            list.asReversed()
        } catch (_: Throwable) {
            emptyList()
        }
    }

    /**
     * Copies the picked image (referenced by content [uri]) into internal
     * storage and writes the new sculpture record. Returns the saved
     * [Sculpture] (with [Sculpture.imageUrl] pointing at the local file).
     */
    suspend fun add(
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
    ): Sculpture = withContext(Dispatchers.IO) {
        val id = "user_${UUID.randomUUID().toString().take(8)}"
        val photoFile = File(uploadsDir, "$id.jpg")

        appContext.contentResolver.openInputStream(sourceImage).use { input ->
            requireNotNull(input) { "Could not read the selected image." }
            FileOutputStream(photoFile).use { output -> input.copyTo(output) }
        }

        val sculpture = Sculpture(
            id = id,
            title = title.trim(),
            description = description.trim(),
            price = price,
            currency = currency,
            style = style.trim().ifBlank { "Contemporary" },
            artist = artist.trim().ifBlank { "Studio Shilpi" },
            region = region.trim().ifBlank { "Shivarapatna, Karnataka" },
            material = material.trim().ifBlank { "Granite" },
            heightCm = heightCm,
            imageUrl = "file://${photoFile.absolutePath}",
            userAdded = true
        )

        val current = loadAll().asReversed().toMutableList()
        current.add(sculpture)
        jsonFile.writeText(gson.toJson(current))
        sculpture
    }

    /** Removes a user sculpture by id (and its photo file). No-op for bundled ids. */
    suspend fun remove(id: String): Boolean = withContext(Dispatchers.IO) {
        val current = loadAll().asReversed().toMutableList()
        val removed = current.removeAll { it.id == id }
        if (removed) {
            jsonFile.writeText(gson.toJson(current))
            File(uploadsDir, "$id.jpg").delete()
        }
        removed
    }

    private companion object {
        const val FILE_NAME = "user_sculptures.json"
        const val UPLOADS_DIR = "uploads"
    }
}
