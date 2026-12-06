package com.vibegram.android.data

import android.content.SharedPreferences
import org.json.JSONArray

class ChatRepository(private val preferences: SharedPreferences) {
    fun defaultChats() = listOf(
        com.vibegram.android.model.Chat("@VibeGram", "Добро пожаловать! Это официальный бот VibeGram.", "сейчас", 1, "V"),
        com.vibegram.android.model.Chat("Избранное", "Заметки и сохранённые сообщения", "вчера", 0, "★"),
        com.vibegram.android.model.Chat("Объявления", "Новости и сообщения владельца", "вчера", 2, "!")
    )

    fun loadMessages(chatName: String): List<String> {
        val raw = preferences.getString(key(chatName), null) ?: return listOf("Добро пожаловать в VibeGram! Это демонстрационный чат.")
        return runCatching {
            val array = JSONArray(raw)
            List(array.length()) { index -> array.getString(index) }
        }.getOrElse { listOf("Добро пожаловать в VibeGram! Это демонстрационный чат.") }
    }

    fun saveMessages(chatName: String, messages: List<String>) {
        val array = JSONArray()
        messages.forEach(array::put)
        preferences.edit().putString(key(chatName), array.toString()).apply()
    }

    private fun key(chatName: String) = "messages_$chatName"
}