package com.vibegram.android.ui.screens

import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vibegram.android.ui.components.Avatar
import com.vibegram.android.ui.theme.*

@Composable
fun ProfileScreen(prefs: SharedPreferences, stars: Int, gram: Int, modifier: Modifier = Modifier) {
    var displayName by remember { mutableStateOf(prefs.getString("display_name", "Пользователь") ?: "Пользователь") }
    var username by remember { mutableStateOf(prefs.getString("username", "user") ?: "user") }
    val virtualId = prefs.getString("virtual_number", "VG-00000000") ?: "VG-00000000"
    Column(modifier.fillMaxWidth().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(20.dp))
        Avatar("V", 82)
        Spacer(Modifier.height(14.dp))
        Text("Профиль VibeGram", fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text("Виртуальный аккаунт", color = VibeMuted, fontSize = 13.sp)
        Spacer(Modifier.height(24.dp))
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(VibePanel).padding(16.dp)) {
            Text("ВНУТРЕННИЙ ID", color = VibeMuted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(virtualId, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("ID VibeGram · не телефонный номер", color = VibeMuted, fontSize = 11.sp, modifier = Modifier.padding(top = 4.dp))
        }
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(value = displayName, onValueChange = { displayName = it; prefs.edit().putString("display_name", it).apply() }, label = { Text("Имя") }, singleLine = true, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = VibeRed, focusedLabelColor = VibeRed, cursorColor = VibeRed))
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(value = username, onValueChange = { value -> username = value.filter { it.isLetterOrDigit() || it == '_' }.take(24).lowercase(); prefs.edit().putString("username", username).apply() }, label = { Text("Username (без @)") }, singleLine = true, modifier = Modifier.fillMaxWidth(), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = VibeRed, focusedLabelColor = VibeRed, cursorColor = VibeRed))
        Spacer(Modifier.height(18.dp))
        Text("@$username", color = VibeRed, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        Spacer(Modifier.height(16.dp))
        Text("⭐ $stars звёзд     ◆ $gram Gram", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        Text("Стартовый бонус начисляется один раз на устройстве", color = VibeMuted, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(14.dp))
        Text("Статус: локальный профиль", color = Color(0xFFFFC857), fontSize = 12.sp)
    }
}