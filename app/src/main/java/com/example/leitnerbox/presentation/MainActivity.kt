package com.example.leitnerbox.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.leitnerbox.presentation.navigation.AppNavigation
import com.example.leitnerbox.presentation.theme.LeitnerBoxTheme
import com.example.leitnerbox.presentation.viewmodel.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val settingsViewModel: SettingsViewModel = hiltViewModel()
            val userSettings by settingsViewModel.userSettings.collectAsState()
            val useDarkTheme = userSettings.isDarkMode

            LeitnerBoxTheme(
                darkTheme = useDarkTheme,
                fontSize = userSettings.fontSize
            ) {
                AppNavigation()
            }
        }
    }
}
