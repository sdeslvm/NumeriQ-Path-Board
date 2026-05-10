package com.example.game2048.engine

import com.example.game2048.data.GameBoard
import com.example.game2048.data.Tile
import kotlin.random.Random

enum class Direction {
    LEFT, RIGHT, UP, DOWN
}

data class MergeResult(
    val newBoard: GameBoard,
    val mergedPositions: Set<Pair<Int, Int>> = emptySet(),
    val slideVectors: Map<Long, Pair<Int, Int>> = emptyMap(),
    val spawnedTileId: Long? = null,
    val isValidMove: Boolean = true,
    val scoreGain: Int = 0
)

class GameEngine {
    private var nextTileId: Long = 1

    fun newGame(): GameBoard {
        nextTileId = 1
        val tile1 = Tile(id = nextTileId++, value = 2, row = 0, col = 0, isNew = true)
        val tile2 = Tile(id = nextTileId++, value = 2, row = 1, col = 1, isNew = true)
        return GameBoard(tiles = listOf(tile1, tile2), score = 0, bestScore = 0, moveCount = 0)
    }

    fun move(board: GameBoard, direction: Direction): MergeResult {
        val oldTiles = board.tiles
        val newTiles = when (direction) {
            Direction.LEFT -> moveLeft(oldTiles)
            Direction.RIGHT -> moveRight(oldTiles)
            Direction.UP -> moveUp(oldTiles)
            Direction.DOWN -> moveDown(oldTiles)
        }

        val newPositions = newTiles.map { it.row to it.col }.sortedWith(compareBy({ it.first }, { it.second }))
        val oldPositions = oldTiles.map { it.row to it.col }.sortedWith(compareBy({ it.first }, { it.second }))
        val positionsChanged = newPositions != oldPositions
        if (!positionsChanged) {
            return MergeResult(board, isValidMove = false)
        }

        val scoreGain = newTiles.sumOf { newTile ->
            oldTiles.find { it.id == newTile.id }?.let { oldTile ->
                if (newTile.value > oldTile.value) newTile.value else 0
            } ?: 0
        }

        val (tilesWithSpawn, spawnedId) = spawnNewTile(newTiles)
        val newScore = board.score + scoreGain
        val newBestScore = maxOf(board.bestScore, newScore)

        val finalBoard = GameBoard(
            tiles = tilesWithSpawn,
            score = newScore,
            bestScore = newBestScore,
            moveCount = board.moveCount + 1
        )

        return MergeResult(
            newBoard = finalBoard,
            mergedPositions = emptySet(),
            slideVectors = emptyMap(),
            spawnedTileId = spawnedId,
            isValidMove = true,
            scoreGain = scoreGain
        )
    }

    fun hasWon(board: GameBoard): Boolean = board.tiles.any { it.value >= 2048 }

    fun hasLost(board: GameBoard): Boolean {
        if (board.tiles.size < 16) return false

        for (tile in board.tiles) {
            val hasNeighbor = board.tiles.any { other ->
                (other.row == tile.row && (other.col == tile.col - 1 || other.col == tile.col + 1) ||
                 other.col == tile.col && (other.row == tile.row - 1 || other.row == tile.row + 1)) &&
                other.value == tile.value
            }
            if (hasNeighbor) return false
        }
        return true
    }

    private fun moveLeft(tiles: List<Tile>): List<Tile> {
        val result = mutableListOf<Tile>()
        repeat(4) { row ->
            val rowTiles = tiles.filter { it.row == row }.sortedBy { it.col }
            val processed = processLine(rowTiles)
            result.addAll(processed.mapIndexed { idx, tile ->
                tile.copy(col = idx)
            })
        }
        return result
    }

    private fun moveRight(tiles: List<Tile>): List<Tile> {
        val result = mutableListOf<Tile>()
        repeat(4) { row ->
            val rowTiles = tiles.filter { it.row == row }.sortedBy { -it.col }
            val processed = processLine(rowTiles)
            result.addAll(processed.mapIndexed { idx, tile ->
                tile.copy(col = 3 - idx)
            })
        }
        return result
    }

    private fun moveUp(tiles: List<Tile>): List<Tile> {
        val result = mutableListOf<Tile>()
        repeat(4) { col ->
            val colTiles = tiles.filter { it.col == col }.sortedBy { it.row }
            val processed = processLine(colTiles)
            result.addAll(processed.mapIndexed { idx, tile ->
                tile.copy(row = idx)
            })
        }
        return result
    }

    private fun moveDown(tiles: List<Tile>): List<Tile> {
        val result = mutableListOf<Tile>()
        repeat(4) { col ->
            val colTiles = tiles.filter { it.col == col }.sortedBy { -it.row }
            val processed = processLine(colTiles)
            result.addAll(processed.mapIndexed { idx, tile ->
                tile.copy(row = 3 - idx)
            })
        }
        return result
    }

    private fun processLine(tiles: List<Tile>): List<Tile> {
        if (tiles.isEmpty()) return emptyList()

        val merged = mutableListOf<Tile>()
        var i = 0

        while (i < tiles.size) {
            if (i + 1 < tiles.size && tiles[i].value == tiles[i + 1].value) {
                val mergedValue = tiles[i].value * 2
                merged.add(tiles[i].copy(value = mergedValue, justMerged = true))
                i += 2
            } else {
                merged.add(tiles[i].copy(justMerged = false))
                i++
            }
        }

        return merged
    }

    private fun spawnNewTile(tiles: List<Tile>): Pair<List<Tile>, Long> {
        val occupied = tiles.map { it.row to it.col }.toSet()
        val empty = (0..3).flatMap { row -> (0..3).map { col -> row to col } }.filter { it !in occupied }

        if (empty.isEmpty()) return tiles to 0L

        val (row, col) = empty[Random.nextInt(empty.size)]
        val value = if (Random.nextDouble() < 0.9) 2 else 4
        val newTile = Tile(id = nextTileId++, value = value, row = row, col = col, isNew = true)

        return (tiles + newTile) to newTile.id
    }
}
