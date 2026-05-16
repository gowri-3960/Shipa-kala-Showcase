package com.shilpakala.showcase.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.shilpakala.showcase.models.Sculpture
import java.net.URLEncoder

/**
 * Builds and launches the WhatsApp "Enquire" intent for a sculpture.
 *
 * Flow:
 *  1. Try the WhatsApp deep link `whatsapp://send?phone=..&text=..` so the message
 *     opens directly inside WhatsApp.
 *  2. If WhatsApp is not installed, fall back to the universal `https://wa.me/<phone>`
 *     URL which works in browsers / WhatsApp Web.
 *  3. If even that resolution fails, surface a friendly toast — never crash.
 */
object WhatsAppHelper {

    /**
     * Configure this with the artisan / studio's WhatsApp number in international
     * format **without** the `+` sign or spaces. Example: `"919876543210"`.
     */
    private const val DEFAULT_STUDIO_PHONE = "919999999999"

    fun enquire(
        context: Context,
        sculpture: Sculpture,
        phone: String = DEFAULT_STUDIO_PHONE
    ) {
        val message = buildString {
            append("Hello, I am interested in Product ID: ")
            append(sculpture.id)
            append(" — \"")
            append(sculpture.title)
            append("\".")
            append("\n\nCould you share availability and shipping details?")
        }
        val encoded = URLEncoder.encode(message, "UTF-8")

        // 1. Try the native WhatsApp app first.
        val direct = Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse("whatsapp://send?phone=$phone&text=$encoded")
            setPackage("com.whatsapp")
        }
        try {
            context.startActivity(direct)
            return
        } catch (_: ActivityNotFoundException) {
            // fall through to wa.me
        }

        // 2. Fall back to the wa.me universal link.
        val webIntent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://wa.me/$phone?text=$encoded")
        )
        try {
            context.startActivity(webIntent)
        } catch (_: ActivityNotFoundException) {
            // 3. Final fallback — never let the user's tap go nowhere.
            Toast.makeText(
                context,
                "WhatsApp is not available on this device.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
