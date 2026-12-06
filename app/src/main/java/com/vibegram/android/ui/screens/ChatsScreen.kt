package com.vibegram.android.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibegram.android.data.ChatRepository
import com.vibegram.android.model.Chat
import com.vibegram.android.ui.components.ChatRow
import com.vibegram.android.ui.theme.VibeMuted
import com.vibegram.android.ui.theme.VibePanel

@Composable
fun ChatsScreen(repository: ChatRepository, onSelect: (Chat) -> Unit, modifier: Modifier = Modifier) {
    var search by remember { mutableStateOf("") }
    val chats = remember { repository.defaultChats() }
    Column(modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(12.dp).clip(RoundedCornerShape(24.dp)).background(VibePanel).padding(horizontal = 14.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Search, null, tint = VibeMuted)
            Spacer(Modifier.width(10.dp))
            BasicTextField(
                value = search, onValueChange = { search = it }, singleLine = true,
                textStyle = TextStyle(color = Color.White, fontSize = 15.sp),
                decorationBox = { inner -> if (search.isEmpty()) Text("Поиск", color = VibeMuted); inner() }
            )
        }
        LazyColumn(Modifier.weight(1f)) {
            items(chats.filter { it.name.contains(search, true) || it.message.contains(search, true) }) { chat ->
                ChatRow(chat) { onSelect(chat) }
            }
        }
    }
}