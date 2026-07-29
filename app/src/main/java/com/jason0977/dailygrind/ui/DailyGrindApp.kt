package com.jason0977.dailygrind.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.jason0977.dailygrind.data.LessonRepository
import com.jason0977.dailygrind.data.ProgressRepository
import com.jason0977.dailygrind.model.PlayerProgress
import com.jason0977.dailygrind.ui.screens.ExplanationScreen
import com.jason0977.dailygrind.ui.screens.HomeScreen
import com.jason0977.dailygrind.ui.screens.ReadingScreen
import com.jason0977.dailygrind.ui.screens.ReflectionScreen
import com.jason0977.dailygrind.ui.screens.RewardScreen
import kotlinx.coroutines.launch
import com.jason0977.dailygrind.ui.screens.JournalScreen

private enum class AppScreen {
    Home,
    Reading,
    Explanation,
    Reflection,
    Reward,
    Journal
}

@Composable
fun DailyGrindApp() {
    val context = LocalContext.current

    val progressRepository = remember(context) {
        ProgressRepository(context)
    }

    val coroutineScope = rememberCoroutineScope()

    var currentScreen by remember {
        mutableStateOf(AppScreen.Home)
    }

    var progress by remember {
        mutableStateOf<PlayerProgress?>(null)
    }

    var reflections by remember {
        mutableStateOf<Map<Int, String>>(emptyMap())
    }

    var activeLessonDay by remember {
        mutableIntStateOf(1)
    }

    LaunchedEffect(progressRepository) {
        progressRepository.progress.collect { savedProgress ->
            progress = savedProgress
        }
    }
    LaunchedEffect(progressRepository) {
        progressRepository.reflections.collect { savedReflections ->
            reflections = savedReflections
        }
    }

    val playerProgress = progress

    if (playerProgress == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }

        return
    }

    val currentLesson = LessonRepository.getLesson(activeLessonDay)
        ?: return

    BackHandler(enabled = currentScreen != AppScreen.Home) {
        currentScreen = when (currentScreen) {
            AppScreen.Reward -> AppScreen.Home
            AppScreen.Journal -> AppScreen.Home
            AppScreen.Reflection -> AppScreen.Explanation
            AppScreen.Explanation -> AppScreen.Reading
            AppScreen.Reading -> AppScreen.Home
            AppScreen.Home -> AppScreen.Home
        }
    }

    when (currentScreen) {
        AppScreen.Home -> {
            HomeScreen(
                progress = playerProgress,
                onStartReading = {
                    activeLessonDay = playerProgress.currentDay
                    currentScreen = AppScreen.Reading
                },
                onOpenJournal = {currentScreen = AppScreen.Journal }
            )
        }
        AppScreen.Journal -> {
            JournalScreen(
                reflections = reflections,
                onBack = {
                    currentScreen = AppScreen.Home
                }
            )
        }
        AppScreen.Reading -> {
            ReadingScreen(
                lesson = currentLesson,
                onBack = {
                    currentScreen = AppScreen.Home
                },
                onContinue = {
                    currentScreen = AppScreen.Explanation
                }
            )
        }

        AppScreen.Explanation -> {
            ExplanationScreen(
                lesson = currentLesson,
                onBack = {
                    currentScreen = AppScreen.Reading
                },
                onContinue = {
                    currentScreen = AppScreen.Reflection
                }
            )
        }

        AppScreen.Reflection -> {
            ReflectionScreen(
                lesson = currentLesson,
                onBack = {
                    currentScreen = AppScreen.Explanation
                },
                onComplete = { reflection ->
                    val updatedProgress =
                        playerProgress.completeDay(currentLesson.day)

                    progress = updatedProgress

                    coroutineScope.launch {
                        progressRepository.saveCompletion(
                            progress = updatedProgress,
                            day = currentLesson.day,
                            reflection = reflection
                        )
                    }

                    currentScreen = AppScreen.Reward
                }
            )
        }

        AppScreen.Reward -> {
            RewardScreen(
                lesson = currentLesson,
                onReturnHome = {
                    currentScreen = AppScreen.Home
                }
            )
        }
    }
}