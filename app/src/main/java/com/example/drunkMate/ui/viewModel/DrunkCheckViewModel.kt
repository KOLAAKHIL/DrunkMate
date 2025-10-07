package com.example.drunkMate.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class DrunkCheckViewModel : ViewModel() {
    private val _question = MutableStateFlow("Say the alphabet backwards 🍻")
    val question: StateFlow<String> = _question

    private val _drunkPercent = MutableStateFlow(0)
    val drunkPercent: StateFlow<Int> = _drunkPercent

    fun submitAnswer(answer: String) {
        viewModelScope.launch {
            _drunkPercent.value = Random.nextInt(10, 100)
        }
    }
}