package com.example.drunkMate.data.repository

import com.example.drunkMate.data.model.Message
import com.example.drunkMate.data.remote.FirestoreSource


class ChatRepository(private val firestore: FirestoreSource) {
    suspend fun sendMessage(sender: String, text: String) =
        firestore.saveMessage(Message(sender, text))

    suspend fun getDrunkResponse(userInput: String): String {
        val responses = listOf(
            "Hehe... brooo, that’s funny! 🍷",
            "Wait... wha—t did u sayyy?? 🤪",
            "Woooo!! Another shot! 🔥🔥"
        )
        return responses.random()
    }
}