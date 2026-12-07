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
            text = "এই অ্যাপ Android-এর নিরাপত্তা সীমাবদ্ধতার কারণে সরাসরি Mobile Data চালু/বন্ধ করতে পারে না। Accessibility চালু করলে Quick Settings খুলে Mobile data অপশন খুঁজতে সাহায্য করবে। ফোনভেদে কাজ নাও করতে পারে।"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, pad, 0, pad)
        }
        val permission = Button(this).apply {
            text = "১. Accessibility চালু করুন"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        val toggle = Button(this).apply {
            text = "২. Mobile Data নিয়ন্ত্রণ খুলুন"
            setOnClickListener {
                DataAccessibilityService.requestQuickSettings()
                info.text = "Quick Settings খোলা হয়েছে। Mobile data / Internet অপশনটি নিজে ট্যাপ করুন। যদি অ্যাপটি অপশনটি খুঁজে না পায়, Quick Settings থেকেই নিয়ন্ত্রণ করুন।"
            }
        }
        layout.addView(title)
        layout.addView(info)
        layout.addView(permission)
        layout.addView(toggle)
        setContentView(layout)
    }
}
