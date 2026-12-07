package com.sabbir.mobiledataswitch

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class DataAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // The user selects the system Mobile data control manually.
    }
    override fun onInterrupt() {}

    companion object {
        @Volatile private var instance: DataAccessibilityService? = null
        fun requestQuickSettings(): Boolean {
            return instance?.performGlobalAction(GLOBAL_ACTION_QUICK_SETTINGS) ?: false
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }
    override fun onDestroy() {
        if (instance === this) instance = null
        super.onDestroy()
    }
}
