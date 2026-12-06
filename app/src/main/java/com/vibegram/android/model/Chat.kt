package com.vibegram.android.model

data class Chat(
    val name: String,
    val message: String,
    val time: String,
    val unread: Int = 0,
    val mark: String = "V"
)