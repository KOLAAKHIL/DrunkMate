package com.example.drunkMate.data.remote


import com.example.drunkMate.data.model.Message
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreSource(
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    suspend fun saveMessage(message: Message) {
        db.collection("messages").add(message).await()
    }
}