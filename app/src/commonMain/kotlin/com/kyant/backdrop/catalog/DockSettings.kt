package com.kyant.backdrop.catalog

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue

/** Live settings for the bottom dock. Updated by the host app (see MainActivity). */
object DockSettings {
    const val DEFAULT_TRANSPARENCY_PERCENT = 60

    /** Opacity of the dock's glass tint: 0f = fully transparent, 1f = opaque. */
    var containerAlpha by mutableFloatStateOf(1f - DEFAULT_TRANSPARENCY_PERCENT / 100f)

    fun setTransparencyPercent(percent: Int) {
        containerAlpha = 1f - percent.coerceIn(0, 100) / 100f
    }
}
