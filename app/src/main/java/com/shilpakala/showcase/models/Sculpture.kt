package com.shilpakala.showcase.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Sculpture(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String,
    @SerializedName("price") val price: Double? = null,
    @SerializedName("currency") val currency: String = "INR",
    @SerializedName("style") val style: String,
    @SerializedName("artist") val artist: String,
    @SerializedName("region") val region: String,
    @SerializedName("material") val material: String,
    @SerializedName("heightCm") val heightCm: Int,
    @SerializedName("imageUrl") val imageUrl: String,
    @SerializedName("gallery") val gallery: List<String> = emptyList(),
    @SerializedName("timeline") val timeline: List<TimelineStep> = emptyList(),

    // ✅ ADD THIS FIELD
    @SerializedName("userAdded") val userAdded: Boolean = false

) : Serializable {

    fun priceLabel(): String {
        val p = price ?: return "Price on request"
        return when (currency.uppercase()) {
            "INR" -> "₹ ${"%,.0f".format(p)}"
            "USD" -> "$ ${"%,.0f".format(p)}"
            else -> "$currency ${"%,.0f".format(p)}"
        }
    }
}