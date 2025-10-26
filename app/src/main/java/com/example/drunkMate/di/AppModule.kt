package com.example.drunkMate.di

import com.example.drunkMate.data.remote.FirebaseAuthSource
import com.example.drunkMate.data.remote.FirestoreSource
import com.example.drunkMate.data.remote.OpenAIService
import com.example.drunkMate.data.repository.AuthRepository
import com.example.drunkMate.data.repository.ChatRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideAuthRepository(): AuthRepository =
        AuthRepository(FirebaseAuthSource())

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides @Singleton
    fun provideChatRepository(): ChatRepository =
        ChatRepository(FirestoreSource())


    @Provides @Singleton
    fun provideOkHttpClient() = OkHttpClient.Builder().build()

    @Provides @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://api.openai.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides @Singleton
    fun provideOpenAIService(retrofit: Retrofit): OpenAIService =
        retrofit.create(OpenAIService::class.java)
}