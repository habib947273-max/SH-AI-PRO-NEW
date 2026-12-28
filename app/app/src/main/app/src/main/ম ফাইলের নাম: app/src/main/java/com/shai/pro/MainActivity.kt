
package com.shai.pro

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.net.Uri
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(28, 45, 28, 28)
        layout.setBackgroundColor(0xFF101820.toInt())

        val title = TextView(this)
        title.text = "SH AI PRO"
        title.textSize = 30f
        title.setTextColor(0xFFFFFFFF.toInt())
        title.gravity = 17
        layout.addView(title)

        val status = TextView(this)
        status.text = "\nAI Trading Assistant\n\nStatus: Demo Mode\n\nChart scanner is not connected yet."
        status.textSize = 18f
        status.setTextColor(0xFFFFFFFF.toInt())
        status.gravity = 17
        layout.addView(status)

        val button = Button(this)
        button.text = "Overlay Permission"
        button.setOnClickListener {
            startActivity(
                Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
            )
        }
        layout.addView(button)

        setContentView(layout)
    }
}
