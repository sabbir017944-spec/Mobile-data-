package com.sabbir.mobiledataswitch

import android.app.Activity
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

        if (intent.getBooleanExtra("open_quick_settings", false)) {
            if (!DataAccessibilityService.requestQuickSettings()) {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
            finish()
            return
        }

        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(pad, pad, pad, pad)
        }
        val title = TextView(this).apply {
            text = "Mobile Data Switch"
            textSize = 26f
            gravity = Gravity.CENTER
        }
        val info = TextView(this).apply {
            text = "এই অ্যাপ সরাসরি Mobile Data চালু/বন্ধ করতে পারে না। Widget চাপলে Quick Settings খুলবে; সেখান থেকে Internet / Mobile data নিজে নির্বাচন করুন।"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, pad, 0, pad)
        }
        val permission = Button(this).apply {
            text = "Accessibility সেটিংস খুলুন"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        val quick = Button(this).apply {
            text = "Quick Settings খুলুন"
            setOnClickListener {
                if (!DataAccessibilityService.requestQuickSettings()) {
                    info.text = "আগে Accessibility সেটিংসে Mobile Data Switch helper চালু করুন।"
                }
            }
        }
        layout.addView(title)
        layout.addView(info)
        layout.addView(permission)
        layout.addView(quick)
        setContentView(layout)
    }
}
