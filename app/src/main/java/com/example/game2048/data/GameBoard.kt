package com.example.game2048.data

data class GameBoard(
    val tiles: List<Tile> = emptyList(),
    val score: Int = 0,
    val bestScore: Int = 0,
    val moveCount: Int = 0
)
