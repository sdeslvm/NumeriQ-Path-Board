package com.example.game2048.ui.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.game2048.R
import com.example.game2048.engine.Direction
import com.example.game2048.ui.board.BoardCanvas
import com.example.game2048.viewmodel.GameViewModel

@Composable
fun GameScreen(
    gameViewModel: GameViewModel,
    onWin: () -> Unit,
    onGameOver: () -> Unit,
    onBack: () -> Unit
) {
    val board = gameViewModel.board.collectAsState()
    val hasWon = gameViewModel.hasWon.collectAsState()
    val hasLost = gameViewModel.hasLost.collectAsState()

    LaunchedEffect(hasWon.value) {
        if (hasWon.value) {
            onWin()
        }
    }

    LaunchedEffect(hasLost.value) {
        if (hasLost.value) {
            onGameOver()
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Background image
        Image(
            painter = painterResource(R.drawable.bg_game),
            contentDescription = "Game Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            // Draw score indicators at top
            val barHeight = 60f
            val barWidth = size.width * 0.8f
            val maxScore = 10000f

            // Current score bar
            val scoreRatio = (board.value.score.toFloat() / maxScore).coerceIn(0f, 1f)

            // Background bar
            drawRoundRect(
                Color(0xFF444444),
                topLeft = Offset((size.width - barWidth) / 2, 40f),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(12f)
            )
            // Score progress
            drawRoundRect(
                Color(0xFF4CAF50),
                topLeft = Offset((size.width - barWidth) / 2, 40f),
                size = Size(barWidth * scoreRatio, barHeight),
                cornerRadius = CornerRadius(12f)
            )

            // Best score bar
            val bestRatio = (board.value.bestScore.toFloat() / maxScore).coerceIn(0f, 1f)
            drawRoundRect(
                Color(0xFF555555),
                topLeft = Offset((size.width - barWidth) / 2, 110f),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(12f)
            )
            drawRoundRect(
                Color(0xFFFFD700),
                topLeft = Offset((size.width - barWidth) / 2, 110f),
                size = Size(barWidth * bestRatio, barHeight),
                cornerRadius = CornerRadius(12f)
            )
        }

        // Menu button below score bars
        Image(
            painter = painterResource(R.drawable.btn_menu_game),
            contentDescription = "Menu",
            modifier = Modifier
                .size(width = 180.dp, height = 70.dp)
                .padding(top = 200.dp)
                .align(Alignment.TopEnd)
                .pointerInput(Unit) {
                    detectTapGestures { onBack() }
                },
            contentScale = ContentScale.FillBounds
        )

        // Game board centered
        Box(modifier = Modifier
            .fillMaxSize()
            .align(Alignment.Center)) {
            BoardCanvas(
                board = board.value,
                onMove = { direction -> gameViewModel.move(direction) },
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}
