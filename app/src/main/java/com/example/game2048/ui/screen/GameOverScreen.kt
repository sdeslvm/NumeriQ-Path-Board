package com.example.game2048.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.game2048.R

@Composable
fun GameOverScreen(
    score: Int,
    bestScore: Int,
    onRestart: () -> Unit,
    onMenu: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Background image
        Image(
            painter = painterResource(R.drawable.bg_menu),
            contentDescription = "Game Over Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.size(60.dp))

            // Game Over icon
            Image(
                painter = painterResource(R.drawable.icon_gameover),
                contentDescription = "Game Over",
                modifier = Modifier.size(150.dp),
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.size(40.dp))

            // Restart button
            MenuButton(
                onClick = onRestart,
                modifier = Modifier.size(width = 280.dp, height = 100.dp),
                iconResId = R.drawable.btn_restart
            )

            Spacer(modifier = Modifier.size(20.dp))

            // Menu button
            MenuButton(
                onClick = onMenu,
                modifier = Modifier.size(width = 280.dp, height = 100.dp),
                iconResId = R.drawable.btn_menu
            )

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}
