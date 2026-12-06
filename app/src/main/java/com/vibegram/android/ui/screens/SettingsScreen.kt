package com.vibegram.android.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.vibegram.messenger.core.NativeBridge
import com.vibegram.android.ui.theme.VibeMuted

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    val nativeLabel = remember { runCatching { NativeBridge.nativeCoreLabel() }.getOrDefault("Native core недоступен") }
    Column(modifier.fillMaxWidth().padding(20.dp)) {
        Text("Настройки", fontSize = 24.sp)
        Text("VibeGram · версия 0.4.0", color = VibeMuted, modifier = Modifier.padding(top = 12.dp))
        Text(nativeLabel, color = VibeMuted, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
        Text("Исходники: Java · Kotlin · JNI · C/C++ · CMake", color = VibeMuted, fontSize = 12.sp, modifier = Modifier.padding(top = 6.dp))
        Text("Независимый мессенджер. Не связан с Telegram.", modifier = Modifier.padding(top = 8.dp))
        Text("Профиль и переписки этой версии хранятся локально на устройстве.", color = VibeMuted, fontSize = 13.sp, modifier = Modifier.padding(top = 12.dp))
    }
}