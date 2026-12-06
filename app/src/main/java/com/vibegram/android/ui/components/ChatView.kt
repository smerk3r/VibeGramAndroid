package com.vibegram.android.ui.components

import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibegram.android.data.ChatRepository
import com.vibegram.android.model.Chat
import com.vibegram.android.ui.theme.VibeBackground
import com.vibegram.android.ui.theme.VibeMuted
import com.vibegram.android.ui.theme.VibePanel
import com.vibegram.android.ui.theme.VibeRed

@Composable
fun ChatView(chat: Chat, prefs: SharedPreferences, onBack: () -> Unit) {
    val repository = remember(prefs) { ChatRepository(prefs) }
    var draft by remember { mutableStateOf("") }
    var messages by remember(chat.name) { mutableStateOf(repository.loadMessages(chat.name)) }
    LaunchedEffect(messages, chat.name) { repository.saveMessages(chat.name, messages) }
    Column(Modifier.fillMaxSize().background(VibeBackground)) {
        Row(Modifier.fillMaxWidth().height(58.dp).background(VibePanel).padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.ArrowBack, "Назад", Modifier.clickable { onBack() }, tint = Color.White)
            Spacer(Modifier.width(14.dp))
            Avatar(chat.mark, 38)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(chat.name, fontWeight = FontWeight.Bold)
                Text(if (chat.name == "@VibeGram") "бот · демо" else "локальный чат · демо", color = VibeMuted, fontSize = 11.sp)
            }
        }
        LazyColumn(Modifier.weight(1f).fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(messages) { msg ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    Text(msg, Modifier.fillMaxWidth(.88f).background(Color(0xFF5B2020), RoundedCornerShape(16.dp)).padding(12.dp), color = Color.White)
                }
            }
        }
        Row(Modifier.fillMaxWidth().background(VibePanel).padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            BasicTextField(value = draft, onValueChange = { draft = it }, modifier = Modifier.weight(1f).padding(12.dp), singleLine = true, textStyle = TextStyle(color = Color.White, fontSize = 15.sp), decorationBox = { inner -> if (draft.isEmpty()) Text("Сообщение…", color = VibeMuted); inner() })
            IconButton(onClick = { if (draft.isNotBlank()) { messages = messages + draft.trim(); draft = "" } }) {
                Icon(Icons.Default.Send, "Отправить", tint = VibeRed)
            }
        }
    }
}