package com.example.leitnerbox.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.leitnerbox.data.repository.SettingsRepository
import com.example.leitnerbox.domain.model.UserSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    val userSettings: StateFlow<UserSettings> = settingsRepository.userSettingsFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserSettings(false, 16f, false)
        )

    fun onDarkModeChanged(isDarkMode: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateIsDarkMode(isDarkMode)
        }
    }

    fun onFontSizeChanged(fontSize: Float) {
        viewModelScope.launch {
            settingsRepository.updateFontSize(fontSize)
        }
    }

    fun onAutoPlayTtsChanged(autoPlayTts: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateAutoPlayTts(autoPlayTts)
        }
    }
}
