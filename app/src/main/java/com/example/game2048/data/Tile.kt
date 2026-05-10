package com.example.game2048.data

data class Tile(
    val id: Long,
    val value: Int,
    val row: Int,
    val col: Int,
    val isNew: Boolean = false,
    val justMerged: Boolean = false
)
