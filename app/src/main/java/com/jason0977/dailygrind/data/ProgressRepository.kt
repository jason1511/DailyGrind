package com.jason0977.dailygrind.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.jason0977.dailygrind.model.PlayerProgress
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.stringPreferencesKey

private val Context.playerProgressDataStore by preferencesDataStore(
    name = "player_progress"
)

class ProgressRepository(context: Context) {

    private val appContext = context.applicationContext

    val progress: Flow<PlayerProgress> =
        appContext.playerProgressDataStore.data
            .catch { exception ->
                if (exception is IOException) {
                    emit(emptyPreferences())
                } else {
                    throw exception
                }
            }
            .map { preferences ->
                preferences.toPlayerProgress()
            }
    val reflections: Flow<Map<Int, String>> =
        appContext.playerProgressDataStore.data
            .catch { exception ->
                if (exception is IOException) {
                    emit(emptyPreferences())
                } else {
                    throw exception
                }
            }
            .map { preferences ->
                (1..7).mapNotNull { day ->
                    val reflection = preferences[reflectionKey(day)]
                        ?.takeIf { it.isNotBlank() }

                    reflection?.let {
                        day to it
                    }
                }.toMap()
            }
    suspend fun saveCompletion(
        progress: PlayerProgress,
        day: Int,
        reflection: String
    ) {
        appContext.playerProgressDataStore.edit { preferences ->
            preferences[COMPLETED_DAYS] =
                progress.completedDays.map(Int::toString).toSet()

            preferences[XP] = progress.xp
            preferences[COINS] = progress.coins
            preferences[STREAK] = progress.streak

            preferences[reflectionKey(day)] = reflection.trim()
        }
    }

    private fun reflectionKey(day: Int) =
        stringPreferencesKey("reflection_day_$day")

    private fun Preferences.toPlayerProgress(): PlayerProgress {
        val completedDays = this[COMPLETED_DAYS]
            .orEmpty()
            .mapNotNull(String::toIntOrNull)
            .filter { it in 1..7 }
            .toSet()

        return PlayerProgress(
            completedDays = completedDays,
            xp = this[XP] ?: 0,
            coins = this[COINS] ?: 0,
            streak = this[STREAK] ?: 0
        )
    }

    private companion object {
        val COMPLETED_DAYS =
            stringSetPreferencesKey("completed_days")

        val XP =
            intPreferencesKey("xp")

        val COINS =
            intPreferencesKey("coins")

        val STREAK =
            intPreferencesKey("streak")
    }
}