package com.blockmaster.game

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

/**
 * Native build smoke-test screen.
 *
 * This is deliberately not presented as the completed game. The original
 * HTML/CSS/JS source and complete gameplay parity still need to be migrated.
 */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(9, 31, 88))
        }

        val title = TextView(this).apply {
            text = "BLOCK MASTER"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Android Native build preview\n\nThe Android module is running.\nThe original game is not yet fully ported."
            textSize = 16f
            setTextColor(Color.rgb(220, 232, 255))
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 0)
        }

        root.addView(title)
        root.addView(status)
        setContentView(root)
    }
}
