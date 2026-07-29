package com.jason0977.dailygrind.ui

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.jason0977.dailygrind.data.LessonRepository
import com.jason0977.dailygrind.model.PlayerProgress
import com.jason0977.dailygrind.ui.screens.ExplanationScreen
import com.jason0977.dailygrind.ui.screens.HomeScreen
import com.jason0977.dailygrind.ui.screens.ReadingScreen
import com.jason0977.dailygrind.ui.screens.ReflectionScreen
import com.jason0977.dailygrind.ui.screens.RewardScreen

private enum class AppScreen {
    Home,
    Reading,
    Explanation,
    Reflection,
    Reward
}

@Composable
fun DailyGrindApp() {
    var currentScreen by remember {
        mutableStateOf(AppScreen.Home)
    }

    var progress by remember {
        mutableStateOf(PlayerProgress())
    }

    var activeLessonDay by remember {
        mutableIntStateOf(progress.currentDay)
    }

    val currentLesson = LessonRepository.getLesson(activeLessonDay)
        ?: return

    BackHandler(enabled = currentScreen != AppScreen.Home) {
        currentScreen = when (currentScreen) {
            AppScreen.Reward -> AppScreen.Home
            AppScreen.Reflection -> AppScreen.Explanation
            AppScreen.Explanation -> AppScreen.Reading
            AppScreen.Reading -> AppScreen.Home
            AppScreen.Home -> AppScreen.Home
        }
    }

    when (currentScreen) {
        AppScreen.Home -> {
            HomeScreen(
                progress = progress,
                onStartReading = {
                    activeLessonDay = progress.currentDay
                    currentScreen = AppScreen.Reading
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
                onComplete = {
                    progress = progress.completeDay(currentLesson.day)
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