package com.jason0977.dailygrind.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jason0977.dailygrind.data.LessonRepository

@Composable
fun JournalScreen(
    reflections: Map<Int, String>,
    onBack: () -> Unit
) {
    val journalEntries = reflections
        .toSortedMap()
        .entries
        .toList()

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
        ) {
            TextButton(
                onClick = onBack,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text("← Back to Home")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Reflection Journal",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Your private reflections are stored only on this device.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (journalEntries.isEmpty()) {
                EmptyJournal()
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(
                        items = journalEntries,
                        key = { entry -> entry.key }
                    ) { entry ->
                        val lesson = LessonRepository.getLesson(entry.key)

                        JournalEntryCard(
                            day = entry.key,
                            title = lesson?.title ?: "Daily Reflection",
                            passageReference = lesson?.passageReference.orEmpty(),
                            reflection = entry.value
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyJournal() {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "Your journal is empty",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Complete your first Daily Grind reflection and it will appear here."
            )
        }
    }
}

@Composable
private fun JournalEntryCard(
    day: Int,
    title: String,
    passageReference: String,
    reflection: String
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "DAY $day",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            if (passageReference.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = passageReference,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = reflection,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun JournalScreenPreview() {
    MaterialTheme {
        JournalScreen(
            reflections = mapOf(
                1 to "I need to trust God more when I feel uncertain.",
                2 to "I can be more patient and present with the people around me."
            ),
            onBack = {}
        )
    }
}