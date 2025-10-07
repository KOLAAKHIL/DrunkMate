package com.example.drunkMate.di

import com.example.drunkMate.data.remote.FirebaseAuthSource
import com.example.drunkMate.data.remote.FirestoreSource
import com.example.drunkMate.data.repository.AuthRepository
import com.example.drunkMate.data.repository.ChatRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideAuthRepository(): AuthRepository =
        AuthRepository(FirebaseAuthSource())

    @Provides @Singleton
    fun provideChatRepository(): ChatRepository =
        ChatRepository(FirestoreSource())
}