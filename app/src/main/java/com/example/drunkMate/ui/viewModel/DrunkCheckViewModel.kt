package com.example.drunkMate.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.drunkMate.data.remote.OpenAIService
import com.example.drunkMate.data.remote.ChatRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DrunkCheckViewModel @Inject constructor(
    private val aiService: OpenAIService
) : ViewModel() {

    private val _question = MutableStateFlow("Describe how you feel 🧠")
    val question: StateFlow<String> = _question

    private val _drunkPercent = MutableStateFlow(0)
    val drunkPercent: StateFlow<Int> = _drunkPercent

    private val _aiComment = MutableStateFlow("")
    val aiComment: StateFlow<String> = _aiComment

    fun submitAnswer(answer: String) {
        viewModelScope.launch {
            val prompt = """
                You are an AI sobriety tester.
                The user provided the following information:
                "$answer"
                Estimate the user's intoxication percentage from 0–100 based on behavioral cues.
                Respond only in this exact JSON format:
                {"drunk_index": <integer>, "comment": "<funny/realistic one-line comment>"}
            """.trimIndent()

            try {
                val body = ChatRequest(
                    messages = listOf(
                        mapOf("role" to "system", "content" to "You analyze intoxication level humorously but realistically."),
                        mapOf("role" to "user", "content" to prompt)
                    )
                )

                val response = aiService.sendMessage(body)
                val content = response.choices.first().message.content

                val jsonRegex = Regex("\\{.*\\}")
                val jsonText = jsonRegex.find(content)?.value ?: "{}"

                val drunkValue = Regex("\"drunk_index\"\\s*:\\s*(\\d+)").find(jsonText)?.groupValues?.get(1)?.toInt() ?: 0
                val comment = Regex("\"comment\"\\s*:\\s*\"([^\"]+)\"").find(jsonText)?.groupValues?.get(1) ?: ""

                _drunkPercent.value = drunkValue
                _aiComment.value = comment
            } catch (e: Exception) {
                e.printStackTrace()
                _aiComment.value = "Couldn't reach AI. Check your network or API key."
            }
        }
    }
}