package com.example.game2048.sound

import android.content.Context
import android.media.MediaPlayer
import android.media.SoundPool
import androidx.compose.runtime.compositionLocalOf
import com.example.game2048.R

class SoundManager(context: Context) {
    private val pool = SoundPool.Builder()
        .setMaxStreams(4)
        .build()
    private val musicPlayer = runCatching {
        MediaPlayer.create(context, R.raw.untitled)?.apply {
            isLooping = true
            setVolume(0.35f, 0.35f)
        }
    }.getOrNull()

    var sfxEnabled: Boolean = true
    var musicEnabled: Boolean = false
        private set

    init {
        try {
            // Load sound files - they can be empty/dummy files
            // slideSoundId = pool.load(context, R.raw.sound_slide, 1)
            // mergeSoundId = pool.load(context, R.raw.sound_merge, 1)
            // winSoundId = pool.load(context, R.raw.sound_win, 1)
            // gameOverSoundId = pool.load(context, R.raw.sound_gameover, 1)
        } catch (e: Exception) {
            // Silently fail - sounds are optional
        }
    }

    fun playSlide() {
        if (sfxEnabled) {
            // pool.play(slideSoundId, 0.7f, 0.7f, 0, 0, 1f)
        }
    }

    fun playMerge() {
        if (sfxEnabled) {
            // pool.play(mergeSoundId, 0.8f, 0.8f, 0, 0, 1f)
        }
    }

    fun playWin() {
        if (sfxEnabled) {
            // pool.play(winSoundId, 1f, 1f, 0, 0, 1f)
        }
    }

    fun playGameOver() {
        if (sfxEnabled) {
            // pool.play(gameOverSoundId, 0.9f, 0.9f, 0, 0, 1f)
        }
    }

    fun setMusicEnabled(enabled: Boolean) {
        musicEnabled = enabled
        val player = musicPlayer ?: return

        if (enabled) {
            if (!player.isPlaying) {
                player.start()
            }
        } else if (player.isPlaying) {
            player.pause()
            player.seekTo(0)
        }
    }

    fun release() {
        musicPlayer?.release()
        pool.release()
    }
}

val LocalSoundManager = compositionLocalOf<SoundManager> {
    error("SoundManager not provided")
}
