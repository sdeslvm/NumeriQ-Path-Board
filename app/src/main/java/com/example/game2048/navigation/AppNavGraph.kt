package com.example.game2048.navigation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.with
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.game2048.ui.screen.AchievementsScreen
import com.example.game2048.ui.screen.GameOverScreen
import com.example.game2048.ui.screen.GameScreen
import com.example.game2048.ui.screen.MenuScreen
import com.example.game2048.ui.screen.SettingsScreen
import com.example.game2048.ui.screen.WinScreen
import com.example.game2048.viewmodel.AchievementViewModel
import com.example.game2048.viewmodel.GameViewModel
import com.example.game2048.viewmodel.SettingsViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
    gameViewModel: GameViewModel,
    settingsViewModel: SettingsViewModel,
    achievementViewModel: AchievementViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "menu",
        enterTransition = { slideInHorizontally(initialOffsetX = { it }) },
        exitTransition = { slideOutHorizontally(targetOffsetX = { -it }) },
        popEnterTransition = { slideInHorizontally(initialOffsetX = { -it }) },
        popExitTransition = { slideOutHorizontally(targetOffsetX = { it }) }
    ) {
        composable("menu") {
            MenuScreen(
                onStartGame = {
                    gameViewModel.newGame()
                    navController.navigate("game")
                },
                onSettings = { navController.navigate("settings") },
                onAchievements = { navController.navigate("achievements") }
            )
        }

        composable("game") {
            GameScreen(
                gameViewModel = gameViewModel,
                onWin = { navController.navigate("win") },
                onGameOver = { navController.navigate("gameover") },
                onBack = { navController.popBackStack("menu", false) }
            )
        }

        composable("settings") {
            SettingsScreen(
                settingsViewModel = settingsViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("achievements") {
            AchievementsScreen(
                achievementViewModel = achievementViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("win") {
            WinScreen(
                score = gameViewModel.board.value.score,
                onContinue = {
                    gameViewModel.continueAfterWin()
                    // Stay in game
                },
                onMenu = { navController.popBackStack("menu", false) }
            )
        }

        composable("gameover") {
            GameOverScreen(
                score = gameViewModel.board.value.score,
                bestScore = gameViewModel.board.value.bestScore,
                onRestart = {
                    gameViewModel.newGame()
                    navController.popBackStack("game", false)
                },
                onMenu = { navController.popBackStack("menu", false) }
            )
        }
    }
}
