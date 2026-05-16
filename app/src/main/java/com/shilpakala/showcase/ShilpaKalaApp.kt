package com.shilpakala.showcase

import android.app.Application
import com.google.android.material.color.DynamicColors

/**
 * Application class — single entry point for app-wide setup.
 * Kept light: applies dynamic Material You colors when supported on Android 12+,
 * everything else (DI, network, repositories) is created on-demand.
 */
class ShilpaKalaApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // Premium gallery look — let the device's wallpaper accent influence gold/beige tints
        // when the user is on Android 12+, otherwise the static palette in colors.xml is used.
        DynamicColors.applyToActivitiesIfAvailable(this)
    }
}
