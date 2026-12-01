package com.kyant.backdrop.catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        loadSettings()

        setContent {
            MainContent()
        }
    }

    override fun onResume() {
        super.onResume()
        // Picks up changes made in the settings screen
        loadSettings()
    }

    private fun loadSettings() {
        val prefs = getSharedPreferences(SettingsActivity.PREFS, MODE_PRIVATE)
        DockSettings.setTransparencyPercent(
            prefs.getInt(
                SettingsActivity.KEY_TRANSPARENCY,
                DockSettings.DEFAULT_TRANSPARENCY_PERCENT
            )
        )
    }
}
