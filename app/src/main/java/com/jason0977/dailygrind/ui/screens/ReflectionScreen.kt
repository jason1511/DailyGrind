package com.jason0977.dailygrind.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jason0977.dailygrind.model.Lesson

@Composable
fun ReflectionScreen(
    lesson: Lesson,
    onBack: () -> Unit,
    onComplete: (String) -> Unit
) {
    var response by rememberSaveable {
        mutableStateOf("")
    }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            TextButton(onClick = onBack) {
                Text("← Back to Explanation")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "REFLECT",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Make it personal",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = "Today’s Question",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = lesson.reflectionQuestion,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = response,
                onValueChange = { response = it },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Your reflection")
                },
                placeholder = {
                    Text("Write a short response…")
                },
                minLines = 4,
                maxLines = 8
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Your response will stay private on your device.",
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    onComplete(response.trim())
                },
                enabled = response.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Complete Today’s Grind")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ReflectionScreenPreview() {
    MaterialTheme {
        ReflectionScreen(
            lesson = Lesson(
                day = 1,
                title = "A New Beginning",
                passageReference = "John 1:1–5",
                passageText = "Prototype passage summary.",
                explanation = "This passage introduces Jesus as the eternal Word.",
                reflectionQuestion = "Where do you need God's light and guidance today?"
            ),
            onBack = {},
            onComplete = {}
        )
    }
}