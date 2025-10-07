package com.example.drunkMate.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.drunkMate.data.model.Message
import com.example.drunkMate.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repo: ChatRepository
) : ViewModel() {

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages

    fun sendMessage(input: String) {
        if (input.isBlank()) return
        viewModelScope.launch {
            val list = _messages.value.toMutableList()
            list.add(Message("You", input))
            val aiReply = repo.getDrunkResponse(input)
            list.add(Message("GlassMate", aiReply))
            _messages.value = list
            repo.sendMessage("You", input)
        }
    }
}