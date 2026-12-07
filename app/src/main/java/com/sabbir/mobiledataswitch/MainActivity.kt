package com.sabbir.mobiledataswitch

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (intent.getBooleanExtra("open_internet_panel", false)) {
            openInternetPanel()
            finish()
            return
        }

        val pad = (22 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(pad, pad, pad, pad)
        }
        val title = TextView(this).apply {
            text = "Mobile Data Switch"
            textSize = 25f
            gravity = Gravity.CENTER
        }
        val info = TextView(this).apply {
            text = "নিচের বাটনে চাপ দিলে ফোনের Internet প্যানেল খুলবে। সেখান থেকে Mobile data চালু বা বন্ধ করুন।"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, pad, 0, pad)
        }
        val open = Button(this).apply {
            text = "মোবাইল ডাটা ON / OFF"
            textSize = 18f
            setOnClickListener { openInternetPanel() }
        }
        layout.addView(title)
        layout.addView(info)
        layout.addView(open)
        setContentView(layout)
    }

    private fun openInternetPanel() {
        try {
            startActivity(Intent("android.settings.panel.action.INTERNET_CONNECTIVITY"))
        } catch (_: ActivityNotFoundException) {
            try {
                startActivity(Intent(Settings.ACTION_WIRELESS_SETTINGS))
            } catch (_: ActivityNotFoundException) {
                startActivity(Intent(Settings.ACTION_SETTINGS))
            }
        }
    }
}
