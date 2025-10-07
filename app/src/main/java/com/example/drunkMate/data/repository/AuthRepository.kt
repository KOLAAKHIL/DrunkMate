package com.example.drunkMate.data.repository

import com.example.drunkMate.data.remote.FirebaseAuthSource


class AuthRepository(private val authSource: FirebaseAuthSource) {
    suspend fun signInWithGoogle(idToken: String) = authSource.signInWithGoogle(idToken)
    fun getUser() = authSource.getCurrentUser()
    fun signOut() = authSource.signOut()
}