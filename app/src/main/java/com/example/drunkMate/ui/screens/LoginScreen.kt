package com.example.drunkMate.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.drunkMate.ui.viewModel.LoginViewModel

@Composable
fun LoginScreen(viewModel: LoginViewModel, navController: NavController) {
    val user by viewModel.currentUser.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("AI GlassMate 🍻", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(24.dp))

        Button(onClick = { viewModel.mockLogin() }) {
            Text("Login (Mock)")
        }

        user?.let { LaunchedEffect(Unit) { navController.navigate("home") } }
    }
}