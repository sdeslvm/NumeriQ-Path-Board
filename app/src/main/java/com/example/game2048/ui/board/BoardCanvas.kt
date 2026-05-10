package com.example.game2048.ui.board

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.VectorConverter
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.game2048.R
import com.example.game2048.data.GameBoard
import com.example.game2048.data.Tile
import com.example.game2048.engine.Direction
import kotlin.math.absoluteValue

@Composable
fun BoardCanvas(
    board: GameBoard,
    onMove: (Direction) -> Unit,
    modifier: Modifier = Modifier
) {
    val boardSizePx = 320.dp
    val gapPx = 8.dp
    val cellSizePx = 72.dp
    val cellTotalSize = 80.dp  // 72 (cell) + 8 (gap) = 80

    data class TilePos(val x: Animatable<Float, AnimationVector1D>, val y: Animatable<Float, AnimationVector1D>)
    val tileAnimations = remember { mutableStateMapOf<Long, TilePos>() }

    board.tiles.forEach { tile ->
        if (tile.id !in tileAnimations) {
            val x = (tile.col.toFloat() * cellTotalSize.value + gapPx.value)
            val y = (tile.row.toFloat() * cellTotalSize.value + gapPx.value)
            tileAnimations[tile.id] = TilePos(
                x = Animatable(x, Float.VectorConverter),
                y = Animatable(y, Float.VectorConverter)
            )
        }
    }

    Box(modifier = modifier
        .size(boardSizePx)
        .pointerInput(Unit) {
            detectDragGestures { change, dragAmount ->
                val (dx, dy) = dragAmount
                val absX = dx.absoluteValue
                val absY = dy.absoluteValue
                val threshold = 50f

                if (absX > threshold || absY > threshold) {
                    val direction = when {
                        absX > absY && dx > 0 -> Direction.RIGHT
                        absX > absY && dx < 0 -> Direction.LEFT
                        dy > 0 -> Direction.DOWN
                        else -> Direction.UP
                    }
                    onMove(direction)
                }
            }
        }
    ) {
        // Board background
        Image(
            painter = painterResource(R.drawable.board_background),
            contentDescription = "Board background",
            modifier = Modifier.size(boardSizePx),
            contentScale = ContentScale.FillBounds
        )

        // Grid cells background
        repeat(4) { row ->
            repeat(4) { col ->
                Image(
                    painter = painterResource(R.drawable.cell_background),
                    contentDescription = "Cell",
                    modifier = Modifier
                        .size(cellSizePx)
                        .offset(
                            x = (col * cellTotalSize.value + gapPx.value).dp,
                            y = (row * cellTotalSize.value + gapPx.value).dp
                        ),
                    contentScale = ContentScale.FillBounds
                )
            }
        }

        // Draw tiles
        board.tiles.forEach { tile ->
            androidx.compose.runtime.key(tile.id) {
                val anim = tileAnimations[tile.id]
                if (anim != null) {
                    LaunchedEffect(tile.row, tile.col) {
                        val newX = (tile.col * cellTotalSize.value + gapPx.value).toFloat()
                        val newY = (tile.row * cellTotalSize.value + gapPx.value).toFloat()
                        anim.x.animateTo(newX, animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMediumLow
                        ))
                        anim.y.animateTo(newY, animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMediumLow
                        ))
                    }

                    TileView(
                        tile = tile,
                        modifier = Modifier
                            .offset(x = anim.x.value.dp, y = anim.y.value.dp)
                            .size(cellSizePx)
                    )
                }
            }
        }
    }
}

@Composable
fun TileView(
    tile: Tile,
    modifier: Modifier = Modifier
) {
    val drawableId = when (tile.value) {
        2 -> R.drawable.creature_2
        4 -> R.drawable.creature_4
        8 -> R.drawable.creature_8
        16 -> R.drawable.creature_16
        32 -> R.drawable.creature_32
        64 -> R.drawable.creature_64
        128 -> R.drawable.creature_128
        256 -> R.drawable.creature_256
        512 -> R.drawable.creature_512
        1024 -> R.drawable.creature_1024
        2048 -> R.drawable.creature_2048
        else -> R.drawable.creature_2
    }

    Image(
        painter = painterResource(drawableId),
        contentDescription = "Creature ${tile.value}",
        modifier = modifier,
        contentScale = ContentScale.FillBounds
    )
}
