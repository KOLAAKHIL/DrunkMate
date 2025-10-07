package com.example.drunkMate.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.drunkMate.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repo: AuthRepository
) : ViewModel() {
    private val _currentUser = MutableStateFlow(repo.getUser())
    val currentUser: StateFlow<com.google.firebase.auth.FirebaseUser?> = _currentUser

    fun mockLogin() {
        viewModelScope.launch {
            // simulate login success
            _currentUser.value = repo.getUser() ?: com.google.firebase.auth.FirebaseAuth.getInstance().currentUser
        }
    }
}