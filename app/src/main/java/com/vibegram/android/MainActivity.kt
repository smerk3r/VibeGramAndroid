package com.vibegram.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import org.vibegram.messenger.core.VibeGramRuntime
import com.vibegram.android.ui.VibeGramApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("vibegram", MODE_PRIVATE)
        if (!prefs.getBoolean("welcome_granted", false)) {
            prefs.edit().putBoolean("welcome_granted", true).putInt("stars", 1000).putInt("gram", 10).apply()
        }
        if (prefs.getString("virtual_number", null) == null) {
            prefs.edit().putString("virtual_number", VibeGramRuntime.createVirtualId()).apply()
        }
        if (prefs.getString("username", null) == null) {
            prefs.edit().putString("username", "user" + prefs.getString("virtual_number", "VG-00000000")!!.takeLast(6)).apply()
        }
        setContent { VibeGramApp(prefs) }
    }
}