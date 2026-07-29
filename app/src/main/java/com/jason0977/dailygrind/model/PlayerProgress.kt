package com.jason0977.dailygrind.model

data class PlayerProgress(
    val completedDays: Set<Int> = emptySet(),
    val xp: Int = 0,
    val coins: Int = 0,
    val streak: Int = 0
) {
    val currentDay: Int
        get() = (1..7).firstOrNull { it !in completedDays } ?: 7

    val journeyProgress: Float
        get() = completedDays.size / 7f

    val isJourneyComplete: Boolean
        get() = completedDays.size == 7

    fun completeDay(day: Int): PlayerProgress {
        if (day !in 1..7 || day in completedDays) {
            return this
        }

        return copy(
            completedDays = completedDays + day,
            xp = xp + 100,
            coins = coins + 25,
            streak = streak + 1
        )
    }
}