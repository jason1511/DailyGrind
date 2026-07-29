package com.jason0977.dailygrind.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jason0977.dailygrind.model.PlayerProgress
import androidx.compose.material3.OutlinedButton

@Composable
fun HomeScreen(
    progress: PlayerProgress,
    onStartReading: () -> Unit,
    onOpenJournal: () -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "DAILY GRIND",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Faith grows one day at a time",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "🧍",
                fontSize = 120.sp
            )

            Text(
                text = "Tired Beginner",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "Complete daily readings to become stronger",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(32.dp))

            PlayerStatsCard(progress = progress)

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = if (progress.isJourneyComplete) {
                    "7-Day Journey Complete"
                } else {
                    "Day ${progress.currentDay} of 7"
                },
                modifier = Modifier.fillMaxWidth(),
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { progress.journeyProgress },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onStartReading,
                enabled = !progress.isJourneyComplete,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (progress.isJourneyComplete) {
                        "Journey Complete"
                    } else {
                        "Start Day ${progress.currentDay} Reading"
                    }
                )
            }
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onOpenJournal,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Open Reflection Journal")
            }
        }
    }
}

@Composable
private fun PlayerStatsCard(progress: PlayerProgress) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            PlayerStat(label = "Streak", value = "🔥 ${progress.streak}")
            PlayerStat(label = "XP", value = "⭐ ${progress.xp}")
            PlayerStat(label = "Coins", value = "🪙 ${progress.coins}")
        }
    }
}

@Composable
private fun PlayerStat(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreen(
            progress = PlayerProgress(),
            onStartReading = {},
            onOpenJournal = {}

        )
    }
}