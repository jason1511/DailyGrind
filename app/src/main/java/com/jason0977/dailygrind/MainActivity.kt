package com.jason0977.dailygrind

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.jason0977.dailygrind.ui.DailyGrindApp
import com.jason0977.dailygrind.ui.theme.DailyGrindTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DailyGrindTheme {
                DailyGrindApp()
            }
        }
    }
}