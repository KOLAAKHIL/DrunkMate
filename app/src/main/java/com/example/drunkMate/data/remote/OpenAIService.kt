package com.example.drunkMate.data.remote

import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

data class ChatRequest(
    val model: String = "gpt-4o-mini",
    val messages: List<Map<String, String>>
)

data class ChatResponse(
    val choices: List<Choice>
)
data class Choice(val message: Message)
data class Message(val role: String, val content: String)

interface OpenAIService {
    @Headers(
        "Content-Type: application/json",
        "Authorization: Bearer YOUR_OPENAI_API_KEY"
    )
    @POST("v1/chat/completions")
    suspend fun sendMessage(@Body body: ChatRequest): ChatResponse
}