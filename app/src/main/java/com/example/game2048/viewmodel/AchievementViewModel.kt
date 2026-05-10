package com.example.game2048.viewmodel

import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import com.example.game2048.data.Achievement
import com.example.game2048.data.AchievementType
import com.example.game2048.data.GameBoard
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AchievementViewModel(private val prefs: SharedPreferences) : ViewModel() {
    private val _achievements = MutableStateFlow(loadAchievements())
    val achievements: StateFlow<List<Achievement>> = _achievements

    fun checkAchievements(board: GameBoard) {
        val current = _achievements.value.toMutableList()
        val maxTile = board.tiles.maxOfOrNull { it.value } ?: 0

        // Check tile value achievements
        listOf(256, 512, 1024, 2048).forEach { value ->
            val achievement = current.find { it.id == "reach_$value" }
            if (achievement != null && !achievement.unlocked && maxTile >= value) {
                val idx = current.indexOf(achievement)
                current[idx] = achievement.copy(unlocked = true, unlockedAtMillis = System.currentTimeMillis())
            }
        }

        // Check score achievements
        listOf(1000, 5000, 10000).forEach { score ->
            val achievement = current.find { it.id == "score_$score" }
            if (achievement != null && !achievement.unlocked && board.score >= score) {
                val idx = current.indexOf(achievement)
                current[idx] = achievement.copy(unlocked = true, unlockedAtMillis = System.currentTimeMillis())
            }
        }

        _achievements.value = current
        saveAchievements(current)
    }

    private fun loadAchievements(): List<Achievement> {
        val defaults = listOf(
            Achievement("reach_256", 256, AchievementType.TILE_VALUE),
            Achievement("reach_512", 512, AchievementType.TILE_VALUE),
            Achievement("reach_1024", 1024, AchievementType.TILE_VALUE),
            Achievement("reach_2048", 2048, AchievementType.TILE_VALUE),
            Achievement("score_1000", 1000, AchievementType.SCORE),
            Achievement("score_5000", 5000, AchievementType.SCORE),
            Achievement("score_10000", 10000, AchievementType.SCORE)
        )
        // In a real app, load from SharedPreferences JSON
        return defaults
    }

    private fun saveAchievements(achievements: List<Achievement>) {
        // In a real app, save to SharedPreferences as JSON
    }
}
