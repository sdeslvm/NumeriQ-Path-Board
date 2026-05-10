package com.example.game2048.viewmodel

import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import com.example.game2048.data.SoundSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SettingsViewModel(private val prefs: SharedPreferences) : ViewModel() {
    private val _settings = MutableStateFlow(loadSettings())
    val settings: StateFlow<SoundSettings> = _settings

    fun toggleSfx() {
        val new = _settings.value.copy(sfxEnabled = !_settings.value.sfxEnabled)
        _settings.value = new
        saveSettings(new)
    }

    fun toggleMusic() {
        val new = _settings.value.copy(musicEnabled = !_settings.value.musicEnabled)
        _settings.value = new
        saveSettings(new)
    }

    private fun loadSettings(): SoundSettings {
        val sfx = prefs.getBoolean("sfx_enabled", true)
        val music = prefs.getBoolean("music_enabled", false)
        return SoundSettings(sfxEnabled = sfx, musicEnabled = music)
    }

    private fun saveSettings(settings: SoundSettings) {
        prefs.edit().apply {
            putBoolean("sfx_enabled", settings.sfxEnabled)
            putBoolean("music_enabled", settings.musicEnabled)
        }.apply()
    }
}
