package com.vibegram.android

import android.os.Bundle
import org.json.JSONArray
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.vibegram.messenger.core.VibeGramRuntime
import org.vibegram.messenger.core.NativeBridge

private val Bg = Color(0xFF090909)
private val Panel = Color(0xFF171717)
private val Red = Color(0xFFE53935)
private val Muted = Color(0xFF929292)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("vibegram", MODE_PRIVATE)
        if (!prefs.getBoolean("welcome_granted", false)) {
            prefs.edit().putBoolean("welcome_granted", true).putInt("stars", 1000).putInt("gram", 10).apply()
        }
        if (prefs.getString("virtual_number", null) == null) {
            val number = VibeGramRuntime.createVirtualId()
            prefs.edit().putString("virtual_number", number).apply()
        }
        if (prefs.getString("username", null) == null) {
            prefs.edit().putString("username", "user" + prefs.getString("virtual_number", "VG-00000000")!!.takeLast(6)).apply()
        }
        setContent {
            VibeGramApp(prefs)
        }
    }
}

private data class Chat(val name: String, val message: String, val time: String, val unread: Int = 0, val mark: String = "V")

@Composable
private fun VibeGramApp(prefs: android.content.SharedPreferences) {
    var page by remember { mutableStateOf(prefs.getString("last_page", "Чаты") ?: "Чаты") }
    val stars = prefs.getInt("stars", 1000)
    val gram = prefs.getInt("gram", 10)
    var selected by remember { mutableStateOf<Chat?>(null) }
    var search by remember { mutableStateOf("") }
    val chats = remember { listOf(
        Chat("@VibeGram", "Добро пожаловать! Это официальный бот VibeGram.", "сейчас", 1, "V"),
        Chat("Избранное", "Заметки и сохранённые сообщения", "вчера", 0, "★"),
        Chat("Объявления", "Новости и сообщения владельца", "вчера", 2, "!")
    ) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Red, background = Bg, surface = Panel, onPrimary = Color.White, onBackground = Color.White, onSurface = Color.White)) {
        Surface(Modifier.fillMaxSize(), color = Bg) {
            if (selected != null) {
                ChatView(selected!!, prefs, onBack = { selected = null })
            } else {
                Column(Modifier.fillMaxSize()) {
                    Row(Modifier.fillMaxWidth().height(58.dp).background(Panel).padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Menu, null, tint = Color.White, modifier = Modifier.size(25.dp))
                        Spacer(Modifier.width(18.dp))
                        Text(if (page == "Чаты") "VibeGram" else page, fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        Text("⭐ $stars", color = Color(0xFFFFD54F), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Spacer(Modifier.width(10.dp))
                        Text("◆ $gram", color = Red, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    if (page == "Чаты") {
                        Row(Modifier.fillMaxWidth().padding(12.dp).clip(RoundedCornerShape(24.dp)).background(Panel).padding(horizontal = 14.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Search, null, tint = Muted)
                            Spacer(Modifier.width(10.dp))
                            BasicTextField(value = search, onValueChange = { search = it }, singleLine = true, textStyle = androidx.compose.ui.text.TextStyle(color = Color.White, fontSize = 15.sp), decorationBox = { inner -> if (search.isEmpty()) Text("Поиск", color = Muted); inner() })
                        }
                        LazyColumn(Modifier.weight(1f)) {
                            items(chats.filter { it.name.contains(search, true) || it.message.contains(search, true) }) { chat ->
                                ChatRow(chat) { selected = chat }
                            }
                        }
                    } else if (page == "Профиль") {
                        ProfilePage(prefs, stars, gram, Modifier.weight(1f))
                    } else {
                        Column(Modifier.weight(1f).fillMaxWidth().padding(20.dp)) {
                            Text("Настройки", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text("VibeGram · версия 0.4.0", color = Muted, modifier = Modifier.padding(top = 12.dp))
                            val nativeLabel = remember { runCatching { NativeBridge.nativeCoreLabel() }.getOrDefault("Native core недоступен") }
                            Text(nativeLabel, color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
                            Text("Исходники: TMessagesProj · Java · JNI · C/C++", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 6.dp))
                            Text("Независимый мессенджер. Не связан с Telegram.", modifier = Modifier.padding(top = 8.dp))
                            Text("Профиль и переписки этой версии хранятся локально на устройстве.", color = Muted, fontSize = 13.sp, modifier = Modifier.padding(top = 12.dp))
                        }
                    }
                    NavigationBar(containerColor = Panel, contentColor = Color.White) {
                        listOf("Чаты", "Профиль", "Настройки").forEach { item ->
                            NavigationBarItem(selected = page == item, onClick = { page = item; prefs.edit().putString("last_page", page).apply() }, icon = {
                                Icon(when(item) { "Чаты" -> Icons.Default.Chat; "Контакты" -> Icons.Default.Person; else -> Icons.Default.Settings }, null)
                            }, label = { Text(item) }, colors = NavigationBarItemDefaults.colors(selectedIconColor = Red, selectedTextColor = Red, indicatorColor = Red.copy(alpha = .14f), unselectedIconColor = Muted, unselectedTextColor = Muted))
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun ProfilePage(prefs: android.content.SharedPreferences, stars: Int, gram: Int, modifier: Modifier = Modifier) {
    var displayName by remember { mutableStateOf(prefs.getString("display_name", "Пользователь") ?: "Пользователь") }
    var username by remember { mutableStateOf(prefs.getString("username", "user") ?: "user") }
    val virtualNumber = prefs.getString("virtual_number", "VG-00000000") ?: "VG-00000000"
    Column(modifier.fillMaxWidth().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(20.dp))
        Avatar("V", 82)
        Spacer(Modifier.height(14.dp))
        Text("Профиль VibeGram", fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text("Виртуальный аккаунт", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(24.dp))
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Panel).padding(16.dp)) {
            Text("ВИРТУАЛЬНЫЙ НОМЕР", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(virtualNumber, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("Внутренний ID VibeGram · не телефонный номер", color = Muted, fontSize = 11.sp, modifier = Modifier.padding(top = 4.dp))
        }
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(value = displayName, onValueChange = { displayName = it; prefs.edit().putString("display_name", it).apply() }, label = { Text("Имя") }, singleLine = true, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Red, focusedLabelColor = Red, cursorColor = Red))
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(value = username, onValueChange = { value -> username = value.filter { it.isLetterOrDigit() || it == '_' }.take(24).lowercase(); prefs.edit().putString("username", username).apply() }, label = { Text("Username (без @)") }, singleLine = true, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Red, focusedLabelColor = Red, cursorColor = Red))
        Spacer(Modifier.height(18.dp))
        Text("@$username", color = Red, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        Spacer(Modifier.height(16.dp))
        Text("⭐ $stars звёзд     ◆ $gram Gram", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Text("Стартовый бонус начисляется один раз на устройстве", color = Muted, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(14.dp))
        Text("Статус: локальный профиль", color = Color(0xFFFFC857), fontSize = 12.sp)
    }
}

@Composable
private fun ChatRow(chat: Chat, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
        Avatar(chat.mark, 54)
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(chat.name, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text(chat.message, color = Muted, fontSize = 13.sp, maxLines = 1)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(chat.time, color = Muted, fontSize = 11.sp)
            if (chat.unread > 0) {
                Spacer(Modifier.height(5.dp))
                Box(Modifier.size(20.dp).background(Red, CircleShape), contentAlignment = Alignment.Center) { Text(chat.unread.toString(), color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold) }
            }
        }
    }
}

@Composable
private fun Avatar(letter: String, size: Int) {
    Box(Modifier.size(size.dp).background(Red, CircleShape), contentAlignment = Alignment.Center) {
        Text(letter, color = Color.White, fontWeight = FontWeight.Bold, fontSize = (size / 2.4).sp)
    }
}

@Composable
private fun ChatView(chat: Chat, prefs: android.content.SharedPreferences, onBack: () -> Unit) {
    val messageKey = "messages_" + chat.name
    var draft by remember { mutableStateOf("") }
    var messages by remember {
        val saved = prefs.getString(messageKey, null)
        mutableStateOf(
            if (saved != null) {
                try {
                    val array = JSONArray(saved)
                    List(array.length()) { index -> array.getString(index) }
                } catch (_: Exception) {
                    listOf("Добро пожаловать в VibeGram! Это демонстрационный чат.")
                }
            } else {
                listOf("Добро пожаловать в VibeGram! Это демонстрационный чат.")
            }
        )
    }
    LaunchedEffect(messages) {
        val array = JSONArray()
        messages.forEach { array.put(it) }
        prefs.edit().putString(messageKey, array.toString()).apply()
    }
    Column(Modifier.fillMaxSize().background(Bg)) {
        Row(Modifier.fillMaxWidth().height(58.dp).background(Panel).padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.ArrowBack, "Назад", Modifier.clickable { onBack() }, tint = Color.White)
            Spacer(Modifier.width(14.dp))
            Avatar(chat.mark, 38)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(chat.name, fontWeight = FontWeight.Bold)
                Text(if (chat.name == "@VibeGram") "бот · демо" else "локальный чат · демо", color = Muted, fontSize = 11.sp)
            }
        }
        LazyColumn(Modifier.weight(1f).fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(messages) { msg ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    Text(msg, Modifier.fillMaxWidth(.88f).background(Color(0xFF5B2020), RoundedCornerShape(16.dp)).padding(12.dp), color = Color.White)
                }
            }
        }
        Row(Modifier.fillMaxWidth().background(Panel).padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            BasicTextField(value = draft, onValueChange = { draft = it }, modifier = Modifier.weight(1f).padding(12.dp), singleLine = true, textStyle = androidx.compose.ui.text.TextStyle(color = Color.White, fontSize = 15.sp), decorationBox = { inner -> if (draft.isEmpty()) Text("Сообщение…", color = Muted); inner() })
            IconButton(onClick = { if (draft.isNotBlank()) { messages = messages + draft.trim(); draft = "" } }) { Icon(Icons.Default.Send, "Отправить", tint = Red) }
        }
    }
}
