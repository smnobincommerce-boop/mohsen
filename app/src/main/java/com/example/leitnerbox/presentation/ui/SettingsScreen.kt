package com.example.leitnerbox.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Scaffold
import androidx.compose.material.Slider
import androidx.compose.material.Switch
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.leitnerbox.presentation.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val userSettings by viewModel.userSettings.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Settings") })
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            Row {
                Text("Dark Mode")
                Switch(
                    checked = userSettings.isDarkMode,
                    onCheckedChange = { viewModel.onDarkModeChanged(it) }
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Font Size: ${userSettings.fontSize}")
            Slider(
                value = userSettings.fontSize,
                onValueChange = { viewModel.onFontSizeChanged(it) },
                valueRange = 12f..24f,
                steps = 6
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row {
                Text("Auto-play TTS")
                Switch(
                    checked = userSettings.autoPlayTts,
                    onCheckedChange = { viewModel.onAutoPlayTtsChanged(it) }
                )
            }
        }
    }
}
