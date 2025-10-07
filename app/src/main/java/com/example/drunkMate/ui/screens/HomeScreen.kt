package com.example.drunkMate.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = { navController.navigate("drunkCheck") },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) { Text("🍷 Drunk Check") }

        Button(
            onClick = { navController.navigate("chat") },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) { Text("🍻 Drunk Friend Chat") }
    }
}
