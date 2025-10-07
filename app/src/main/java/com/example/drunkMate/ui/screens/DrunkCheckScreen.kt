package com.example.drunkMate.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.drunkMate.ui.viewModel.DrunkCheckViewModel


@Composable
fun DrunkCheckScreen(viewModel: DrunkCheckViewModel) {
    val question by viewModel.question.collectAsState()
    val drunkPercent by viewModel.drunkPercent.collectAsState()

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(question, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        var answer by remember { mutableStateOf("") }
        TextField(value = answer, onValueChange = { answer = it })

        Spacer(Modifier.height(16.dp))
        Button(onClick = { viewModel.submitAnswer(answer) }) { Text("Submit") }

        Spacer(Modifier.height(24.dp))
        if (drunkPercent > 0)
            Text("You are 🍺 $drunkPercent% drunk!")
    }
}