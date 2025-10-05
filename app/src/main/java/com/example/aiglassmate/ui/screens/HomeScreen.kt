package com.example.aiglassmate.ui.screens

import androidx.compose.runtime.Composable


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
        ) {
            Text("🍷 Drunk Check")
        }

        Button(
            onClick = { navController.navigate("chat") },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        ) {
            Text("🍻 Drunk Friend Chat")
        }
    }
}
