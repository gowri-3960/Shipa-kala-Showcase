package com.shilpakala.showcase.models

import java.io.Serializable

/**
 * A carving style explained on the Heritage screen
 * (e.g. Hoysala, Chola, Pallava, Vijayanagara).
 */
data class HeritageStyle(
    val name: String,
    val era: String,
    val origin: String,
    val description: String,
    val imageUrl: String
) : Serializable
