package com.sabbir.mobiledataswitch

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class DataAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Intentionally does not click system controls automatically.
        // Android/OEM Quick Settings layouts vary; user confirms the Mobile data action.
    }
    override fun onInterrupt() {}

    companion object {
        @Volatile private var instance: DataAccessibilityService? = null
        fun requestQuickSettings() { instance?.performGlobalAction(GLOBAL_ACTION_QUICK_SETTINGS) }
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
