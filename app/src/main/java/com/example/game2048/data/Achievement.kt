package com.example.game2048.data

data class Achievement(
    val id: String,
    val requiredValue: Int = 0,
    val type: AchievementType = AchievementType.TILE_VALUE,
    val unlocked: Boolean = false,
    val unlockedAtMillis: Long? = null
)

enum class AchievementType {
    TILE_VALUE,
    SCORE,
    MOVE_COUNT,
    GAMEPLAY_MILESTONE
}
