package com.shilpakala.showcase.utils

import android.content.Context
import java.io.IOException

/**
 * Tiny helper around the AssetManager so callers don't need to repeat the
 * try/use plumbing every time they want to read a bundled JSON file.
 */
object JsonUtil {

    @Throws(IOException::class)
    fun readAsset(context: Context, fileName: String): String {
        return context.assets.open(fileName)
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }
    }
}
