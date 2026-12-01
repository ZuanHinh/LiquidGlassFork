package com.kyant.backdrop.catalog

import android.app.Activity
import android.os.Bundle
import android.util.TypedValue
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Opened from the system "App info" page ("Additional settings in the app").
 * Lets the user choose how transparent the dock is.
 */
class SettingsActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences(PREFS, MODE_PRIVATE)
        var percent = prefs.getInt(KEY_TRANSPARENCY, DockSettings.DEFAULT_TRANSPARENCY_PERCENT)

        fun dp(v: Int) = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP, v.toFloat(), resources.displayMetrics
        ).toInt()

        val title = TextView(this).apply {
            text = "Độ trong suốt của thanh dock"
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 22f)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        }
        val value = TextView(this).apply {
            text = "$percent%"
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
            gravity = Gravity.END
        }
        val hint = TextView(this).apply {
            text = "0% = đặc nhất, 100% = trong suốt hoàn toàn. Mặc định: ${DockSettings.DEFAULT_TRANSPARENCY_PERCENT}%."
            setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f)
            alpha = 0.7f
        }
        val seek = SeekBar(this).apply {
            max = 100
            progress = percent
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(sb: SeekBar, p: Int, fromUser: Boolean) {
                    percent = p
                    value.text = "$p%"
                }

                override fun onStartTrackingTouch(sb: SeekBar) {}

                override fun onStopTrackingTouch(sb: SeekBar) {
                    prefs.edit().putInt(KEY_TRANSPARENCY, percent).apply()
                }
            })
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(24), dp(24), dp(24))
            addView(title)
            addView(value, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = dp(24) })
            addView(seek, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ))
            addView(hint, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = dp(8) })
        }
        // Keep content clear of the status bar / navigation bar (edge-to-edge)
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(dp(24), dp(24) + bars.top, dp(24), dp(24) + bars.bottom)
            insets
        }
        setContentView(root)
    }

    companion object {
        const val PREFS = "dock_settings"
        const val KEY_TRANSPARENCY = "transparency_percent"
    }
}
