package com.example.game2048

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.game2048.navigation.AppNavGraph
import com.example.game2048.sound.LocalSoundManager
import com.example.game2048.sound.SoundManager
import com.example.game2048.ui.theme.Game2048Theme
import com.example.game2048.viewmodel.AchievementViewModel
import com.example.game2048.viewmodel.GameViewModel
import com.example.game2048.viewmodel.SettingsViewModel

class GameActivity : ComponentActivity() {
    private lateinit var soundManager: SoundManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        soundManager = SoundManager(this)
        val prefs = getSharedPreferences("game_prefs", Context.MODE_PRIVATE)
        val gameViewModel = GameViewModel()
        val settingsViewModel = SettingsViewModel(prefs)
        val achievementViewModel = AchievementViewModel(prefs)
        soundManager.setMusicEnabled(settingsViewModel.settings.value.musicEnabled)

        setContent {
            val settings = settingsViewModel.settings.collectAsState()

            LaunchedEffect(settings.value.musicEnabled) {
                soundManager.setMusicEnabled(settings.value.musicEnabled)
            }

            Game2048Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Black
                ) {
                    CompositionLocalProvider(LocalSoundManager provides soundManager) {
                        AppNavGraph(
                            gameViewModel = gameViewModel,
                            settingsViewModel = settingsViewModel,
                            achievementViewModel = achievementViewModel
                        )
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        soundManager.release()
    }
}
