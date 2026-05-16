package com.shilpakala.showcase.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable

/**
 * One step in the sculpture's "block to final statue" Work-in-Progress timeline.
 */
data class TimelineStep(
    @SerializedName("stage") val stage: String,
    @SerializedName("description") val description: String,
    @SerializedName("imageUrl") val imageUrl: String,
    @SerializedName("dayLabel") val dayLabel: String
) : Serializable
