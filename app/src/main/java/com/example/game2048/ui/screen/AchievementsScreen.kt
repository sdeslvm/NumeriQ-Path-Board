package com.example.game2048.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.game2048.R
import com.example.game2048.ui.theme.MenuBackground
import com.example.game2048.viewmodel.AchievementViewModel

@Composable
fun AchievementsScreen(
    achievementViewModel: AchievementViewModel,
    onBack: () -> Unit
) {
    val achievements = achievementViewModel.achievements.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background image
        Image(
            painter = painterResource(R.drawable.bg_achievements),
            contentDescription = "Achievements Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Back button at top
            Image(
                painter = painterResource(R.drawable.btn_back_large),
                contentDescription = "Back",
                modifier = Modifier
                    .size(width = 200.dp, height = 80.dp)
                    .padding(10.dp)
                    .align(Alignment.Start)
                    .pointerInput(Unit) {
                        detectTapGestures { onBack() }
                    },
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.size(20.dp))

            // Achievement grid (2 columns with large blocks)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 15.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                achievements.value.chunked(2).forEach { rowAchievements ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize(0.5f)
                            .padding(bottom = 20.dp),
                        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(15.dp)
                    ) {
                        rowAchievements.forEach { achievement ->
                            val tier = when {
                                achievement.requiredValue >= 2048 -> 4
                                achievement.requiredValue >= 1024 -> 3
                                achievement.requiredValue >= 512 -> 2
                                else -> 1
                            }

                            val drawableId = if (achievement.unlocked) {
                                when (tier) {
                                    1 -> R.drawable.achievement_block_tier1_unlocked
                                    2 -> R.drawable.achievement_block_tier2_unlocked
                                    3 -> R.drawable.achievement_block_tier3_unlocked
                                    4 -> R.drawable.achievement_block_tier4_unlocked
                                    else -> R.drawable.achievement_block_tier1_unlocked
                                }
                            } else {
                                when (tier) {
                                    1 -> R.drawable.achievement_block_tier1_locked
                                    2 -> R.drawable.achievement_block_tier2_locked
                                    3 -> R.drawable.achievement_block_tier3_locked
                                    4 -> R.drawable.achievement_block_tier4_locked
                                    else -> R.drawable.achievement_block_tier1_locked
                                }
                            }

                            Image(
                                painter = painterResource(drawableId),
                                contentDescription = "Achievement ${achievement.id}",
                                modifier = Modifier
                                    .size(width = 160.dp, height = 190.dp)
                                    .weight(1f),
                                contentScale = ContentScale.FillBounds
                            )
                        }

                        // Add spacer if odd number of achievements
                        if (rowAchievements.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}
