package com.example.game2048.data

sealed class GameState {
    object Menu : GameState()
    data class Playing(val board: GameBoard) : GameState()
    data class Won(val board: GameBoard) : GameState()
    data class GameOver(val board: GameBoard) : GameState()
    object Settings : GameState()
    object Achievements : GameState()
}
