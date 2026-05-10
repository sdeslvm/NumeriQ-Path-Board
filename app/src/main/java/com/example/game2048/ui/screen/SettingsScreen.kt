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
import com.example.game2048.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    settingsViewModel: SettingsViewModel,
    onBack: () -> Unit
) {
    val settings = settingsViewModel.settings.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background image
        Image(
            painter = painterResource(R.drawable.bg_settings),
            contentDescription = "Settings Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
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

            Spacer(modifier = Modifier.size(40.dp))

            // SFX button - changes based on state
            Image(
                painter = painterResource(
                    if (settings.value.sfxEnabled) R.drawable.btn_sfx_on else R.drawable.btn_sfx_off
                ),
                contentDescription = "SFX Toggle",
                modifier = Modifier
                    .size(width = 200.dp, height = 80.dp)
                    .pointerInput(Unit) {
                        detectTapGestures {
                            settingsViewModel.toggleSfx()
                        }
                    },
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.size(40.dp))

            // Music button - changes based on state
            Image(
                painter = painterResource(
                    if (settings.value.musicEnabled) R.drawable.btn_music_on else R.drawable.btn_music_off
                ),
                contentDescription = "Music Toggle",
                modifier = Modifier
                    .size(width = 200.dp, height = 80.dp)
                    .pointerInput(Unit) {
                        detectTapGestures {
                            settingsViewModel.toggleMusic()
                        }
                    },
                contentScale = ContentScale.FillBounds
            )
        }
    }
}