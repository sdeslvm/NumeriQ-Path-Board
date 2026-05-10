package com.example.game2048.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.game2048.data.GameBoard
import com.example.game2048.engine.Direction
import com.example.game2048.engine.GameEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GameViewModel : ViewModel() {
    private val engine = GameEngine()

    private val _board = MutableStateFlow(engine.newGame())
    val board: StateFlow<GameBoard> = _board

    private val _hasWon = MutableStateFlow(false)
    val hasWon: StateFlow<Boolean> = _hasWon

    private val _hasLost = MutableStateFlow(false)
    val hasLost: StateFlow<Boolean> = _hasLost

    fun newGame() {
        _board.value = engine.newGame()
        _hasWon.value = false
        _hasLost.value = false
    }

    fun move(direction: Direction) {
        val current = _board.value
        val result = engine.move(current, direction)

        if (result.isValidMove) {
            _board.value = result.newBoard

            if (!_hasWon.value && engine.hasWon(result.newBoard)) {
                _hasWon.value = true
            }

            if (engine.hasLost(result.newBoard)) {
                _hasLost.value = true
            }
        }
    }

    fun continueAfterWin() {
        _hasWon.value = false
    }
}
