package com.vibegram.android.ui

import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibegram.android.data.ChatRepository
import com.vibegram.android.model.Chat
import com.vibegram.android.ui.components.ChatView
import com.vibegram.android.ui.screens.ChatsScreen
import com.vibegram.android.ui.screens.ProfileScreen
import com.vibegram.android.ui.screens.SettingsScreen
import com.vibegram.android.ui.theme.*

@Composable
fun VibeGramApp(prefs: SharedPreferences) {
    var page by remember { mutableStateOf(prefs.getString("last_page", "Чаты") ?: "Чаты") }
    var selected by remember { mutableStateOf<Chat?>(null) }
    val stars = prefs.getInt("stars", 1000)
    val gram = prefs.getInt("gram", 10)
    val repository = remember(prefs) { ChatRepository(prefs) }
    VibeGramTheme {
        Surface(Modifier.fillMaxSize(), color = VibeBackground) {
            if (selected != null) {
                ChatView(selected!!, prefs, onBack = { selected = null })
            } else {
                Column(Modifier.fillMaxSize()) {
                    Row(Modifier.fillMaxWidth().height(58.dp).background(VibePanel).padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Menu, null, tint = Color.White, modifier = Modifier.size(25.dp))
                        Spacer(Modifier.width(18.dp))
                        Text(if (page == "Чаты") "VibeGram" else page, fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        Text("⭐ $stars", color = Color(0xFFFFD54F), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Spacer(Modifier.width(10.dp))
                        Text("◆ $gram", color = VibeRed, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    when (page) {
                        "Чаты" -> ChatsScreen(repository, onSelect = { selected = it }, modifier = Modifier.weight(1f))
                        "Профиль" -> ProfileScreen(prefs, stars, gram, modifier = Modifier.weight(1f))
                        else -> SettingsScreen(modifier = Modifier.weight(1f))
                    }
                    NavigationBar(containerColor = VibePanel, contentColor = Color.White) {
                        listOf("Чаты", "Профиль", "Настройки").forEach { item ->
                            NavigationBarItem(
                                selected = page == item,
                                onClick = { page = item; prefs.edit().putString("last_page", page).apply() },
                                icon = { Icon(when (item) { "Чаты" -> Icons.Default.Chat; "Профиль" -> Icons.Default.Person; else -> Icons.Default.Settings }, null) },
                                label = { Text(item) },
                                colors = NavigationBarItemDefaults.colors(selectedIconColor = VibeRed, selectedTextColor = VibeRed, indicatorColor = VibeRed.copy(alpha = .14f), unselectedIconColor = VibeMuted, unselectedTextColor = VibeMuted)
                            )
                        }
                    }
                }
            }
        }
    }
}