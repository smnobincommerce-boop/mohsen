package com.example.leitnerbox.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(
    onNavigateToReview: () -> Unit,
    onNavigateToImportExport: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToSearch: () -> Unit,
    onNavigateToStats: () -> Unit,
    onNavigateToLessons: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Leitner Box") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(onClick = onNavigateToReview) {
                Text("Start Review")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onNavigateToImportExport) {
                Text("Import / Export")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onNavigateToSettings) {
                Text("Settings")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onNavigateToSearch) {
                Text("Search")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onNavigateToStats) {
                Text("Statistics")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onNavigateToLessons) {
                Text("Lessons")
            }
        }
    }
}
