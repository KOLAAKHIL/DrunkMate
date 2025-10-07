package com.example.drunkMate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.drunkMate.ui.screens.ChatScreen
import com.example.drunkMate.ui.screens.DrunkCheckScreen
import com.example.drunkMate.ui.screens.HomeScreen
import com.example.drunkMate.ui.screens.LoginScreen
import com.example.drunkMate.ui.theme.AiGlassMateTheme
import com.example.drunkMate.ui.viewModel.ChatViewModel
import com.example.drunkMate.ui.viewModel.DrunkCheckViewModel
import com.example.drunkMate.ui.viewModel.LoginViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AiGlassMateTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    GlassMateNavHost()
                }
            }
        }
    }
}

@Composable
fun GlassMateNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            val loginViewModel: LoginViewModel = hiltViewModel()
            LoginScreen(viewModel = loginViewModel, navController = navController)
        }
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("drunkCheck") {
            val drunkCheckViewModel: DrunkCheckViewModel = hiltViewModel()
            DrunkCheckScreen(viewModel = drunkCheckViewModel)
        }
        composable("chat") {
            val chatViewModel: ChatViewModel = hiltViewModel()
            ChatScreen(viewModel = chatViewModel)
        }
    }
}