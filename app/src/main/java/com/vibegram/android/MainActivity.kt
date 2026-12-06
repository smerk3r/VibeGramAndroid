package com.vibegram.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF111126)
private val Purple = Color(0xFF7657F6)
private val Pink = Color(0xFFDB65C9)
private val Muted = Color(0xFF9B9BB5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("vibegram", MODE_PRIVATE)
        val firstRun = !prefs.getBoolean("welcome_granted", false)
        if (firstRun) {
            prefs.edit().putBoolean("welcome_granted", true)
                .putInt("stars", 1000).putInt("gram", 10).apply()
        }
        setContent {
            var stars by remember { mutableIntStateOf(prefs.getInt("stars", 1000)) }
            var gram by remember { mutableIntStateOf(prefs.getInt("gram", 10)) }
            VibeGramApp(stars, gram)
        }
    }
}

@Composable
private fun VibeGramApp(stars: Int, gram: Int) {
    var page by remember { mutableStateOf("Чаты") }
    var selectedChat by remember { mutableStateOf<String?>(null) }
    var draft by remember { mutableStateOf("") }
    val chats = remember {
        listOf(
            Chat("@VibeGram", "Добро пожаловать! Это официальный бот VibeGram.", "Сейчас"),
            Chat("Объявления", "Новости и сообщения владельца", "Вчера"),
            Chat("Избранное", "Личные заметки", "Пн")
        )
    }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Color(0xFF1B1B35), primary = Purple,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            Column(Modifier.fillMaxSize()) {
                Header(stars, gram)
                if (selectedChat != null) {
                    ChatScreen(selectedChat!!, draft, { draft = it }, { draft = "" }, { selectedChat = null })
                } else {
                    when (page) {
                        "Чаты" -> ChatsScreen(chats) { selectedChat = it }
                        "Профиль" -> ProfileScreen(stars, gram)
                        else -> SettingsScreen()
                    }
                }
                if (selectedChat == null) {
                    NavigationBar(containerColor = Color(0xFF19192F), contentColor = Color.White) {
                        listOf("Чаты", "Профиль", "Настройки").forEach { item ->
                            NavigationBarItem(
                                selected = page == item,
                                onClick = { page = item },
                                icon = {
                                    Icon(
                                        when (item) {
                                            "Чаты" -> Icons.Default.ChatBubble
                                            "Профиль" -> Icons.Default.Person
                                            else -> Icons.Default.Settings
                                        }, contentDescription = item
                                    )
                                },
                                label = { Text(item) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = Color.White,
                                    indicatorColor = Purple
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Header(stars: Int, gram: Int) {
    Row(
        Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(Purple, Pink)))
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text("VibeGram", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            Text("Твой приватный мессенджер", color = Color.White.copy(alpha = .85f), fontSize = 12.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text("⭐ $stars", color = Color.White, fontWeight = FontWeight.Bold)
            Text("◆ $gram Gram", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
        }
    }
}

private data class Chat(val name: String, val message: String, val time: String)

@Composable
private fun ChatsScreen(chats: List<Chat>, onOpen: (String) -> Unit) {
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        Text("Сообщения", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(14.dp))
        chats.forEach { chat ->
            Row(
                Modifier.fillMaxWidth().padding(vertical = 6.dp)
                    .background(Color(0xFF20203B), RoundedCornerShape(18.dp))
                    .clickable { onOpen(chat.name) }.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(48.dp).background(Brush.linearGradient(listOf(Purple, Pink)), CircleShape), contentAlignment = Alignment.Center) {
                    Text(chat.name.take(1).uppercase(), fontWeight = FontWeight.Bold, color = Color.White)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(chat.name, fontWeight = FontWeight.Bold)
                    Text(chat.message, color = Muted, fontSize = 12.sp, maxLines = 1)
                }
                Text(chat.time, color = Muted, fontSize = 11.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Это демонстрационная сборка: переписка пока хранится только на устройстве.", color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun ChatScreen(name: String, draft: String, onDraft: (String) -> Unit, onSend: () -> Unit, onBack: () -> Unit) {
    var sent by remember(name) { mutableStateOf(listOf("Добро пожаловать в VibeGram! Это тестовый чат.")) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("‹", fontSize = 32.sp, modifier = Modifier.clickable { onBack() }.padding(end = 12.dp))
            Column {
                Text(name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(if (name == "@VibeGram") "официальный бот · демо" else "локальный чат · демо", color = Muted, fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(18.dp))
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(sent) { message ->
                Text(message, Modifier.fillMaxWidth(.88f).background(Color(0xFF29264A), RoundedCornerShape(16.dp)).padding(14.dp))
            }
            if (name == "@VibeGram") {
                item {
                    Text("Бот показывает приветственное сообщение. Подключение кодов подтверждения и рассылки владельца добавим после настройки защищённого сервера.", color = Muted, fontSize = 12.sp)
                }
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = draft, onValueChange = onDraft, modifier = Modifier.weight(1f),
                placeholder = { Text("Сообщение…") }, shape = RoundedCornerShape(22.dp),
                singleLine = true
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                if (draft.isNotBlank()) {
                    sent = sent + draft.trim()
                    onSend()
                }
            }, shape = CircleShape, contentPadding = PaddingValues(14.dp)) { Text("➤") }
        }
    }
}

@Composable
private fun ProfileScreen(stars: Int, gram: Int) {
    Column(Modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(24.dp))
        Box(Modifier.size(92.dp).background(Brush.linearGradient(listOf(Purple, Pink)), CircleShape), contentAlignment = Alignment.Center) {
            Text("V", fontSize = 42.sp, fontWeight = FontWeight.ExtraBold)
        }
        Spacer(Modifier.height(12.dp))
        Text("Мой профиль", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("@new_user", color = Muted)
        Spacer(Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            BalanceCard("Звёзды", "⭐ $stars")
            BalanceCard("Gram", "◆ $gram")
        }
        Spacer(Modifier.height(18.dp))
        Text("Бонусы выдаются один раз при первом запуске на этом устройстве.", color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun BalanceCard(title: String, value: String) {
    Column(Modifier.background(Color(0xFF20203B), RoundedCornerShape(18.dp)).padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Muted)
        Text(value, fontWeight = FontWeight.Bold, fontSize = 20.sp)
    }
}

@Composable
private fun SettingsScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Настройки", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Text("Версия приложения: 0.1.0", color = Muted)
        Text("VibeGram — независимый проект, не связанный с Telegram.", modifier = Modifier.padding(top = 12.dp))
        Text("Сервер, синхронизация аккаунтов и push-уведомления будут подключены следующим этапом.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 10.dp))
    }
}
