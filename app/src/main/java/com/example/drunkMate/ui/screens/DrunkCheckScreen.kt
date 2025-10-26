package com.example.drunkMate.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.drunkMate.ui.viewModel.DrunkCheckViewModel

@Composable
fun DrunkCheckScreen(
    viewModel: DrunkCheckViewModel = hiltViewModel()
) {
    val question by viewModel.question.collectAsState()
    val drunkPercent by viewModel.drunkPercent.collectAsState()
    val aiComment by viewModel.aiComment.collectAsState()

    var answer by remember { mutableStateOf("") }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(question, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = answer,
            onValueChange = { answer = it },
            label = { Text("Your answer / feelings") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { viewModel.submitAnswer(answer) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Analyze 🍻")
        }

        Spacer(Modifier.height(30.dp))

        if (drunkPercent > 0) {
            LinearProgressIndicator(
                progress = { drunkPercent / 100f },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
            )
            Spacer(Modifier.height(8.dp))
            Text("You are 🍺 $drunkPercent% drunk!", style = MaterialTheme.typography.bodyLarge)
            Spacer(Modifier.height(6.dp))
            Text(aiComment, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
