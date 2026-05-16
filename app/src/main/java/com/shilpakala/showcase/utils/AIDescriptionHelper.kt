package com.shilpakala.showcase.utils

import com.shilpakala.showcase.models.Sculpture
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.random.Random

/**
 * GenAI bonus feature (mocked).
 *
 * In production this would call Gemini / OpenAI Vision with the sculpture image.
 * For an offline, deterministic demo we generate a poetic description from the
 * sculpture's metadata. The simulated network delay and the small randomisation
 * keep the UX honest about the fact that it's an "AI" call.
 *
 * Swap [generate] for a real API client (Retrofit) to wire in a live model.
 */
object AIDescriptionHelper {

    suspend fun generate(sculpture: Sculpture): String = withContext(Dispatchers.Default) {
        // Pretend we're calling a model.
        delay(1100)

        val openings = listOf(
            "Carved by a single pair of hands in ${sculpture.region},",
            "Drawn out of a single block of ${sculpture.material.lowercase()},",
            "A study in restraint —",
            "Held in the ${sculpture.style} tradition,"
        )
        val middles = listOf(
            "this ${sculpture.heightCm} cm piece holds the quiet weight of an older world.",
            "the figure rests in mid-breath, more presence than object.",
            "every line was measured against the proportions in the Shilpa Shastra.",
            "the stone seems to remember the shape it was always meant to take."
        )
        val closings = listOf(
            "A piece for collectors who notice silence.",
            "Heirloom by intention, not by accident.",
            "Suited to a study, a temple wall, or a quiet corner of a home.",
            "It is unhurried. So is the gaze it rewards."
        )
        val r = Random(sculpture.id.hashCode())
        listOf(
            openings[r.nextInt(openings.size)],
            middles[r.nextInt(middles.size)],
            closings[r.nextInt(closings.size)]
        ).joinToString(" ")
    }

    /** Suggest 3 evocative title options for a sculpture. */
    suspend fun suggestTitles(sculpture: Sculpture): List<String> = withContext(Dispatchers.Default) {
        delay(700)
        val themes = listOf(
            "Stillness", "Threshold", "Lineage", "Quiet Hours",
            "The First Light", "Inheritance", "After the Chisel", "Patience in Stone"
        )
        val r = Random(sculpture.id.hashCode() + 7)
        themes.shuffled(r).take(3)
    }
}
