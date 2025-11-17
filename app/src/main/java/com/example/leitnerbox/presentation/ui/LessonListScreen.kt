package com.example.leitnerbox.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.leitnerbox.presentation.viewmodel.LessonListViewModel

@Composable
fun LessonListScreen(
    viewModel: LessonListViewModel = hiltViewModel(),
    onNavigateToReview: (String) -> Unit
) {
    val lessons by viewModel.lessons.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Lessons") })
        }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier.padding(paddingValues)) {
            items(lessons) { lesson ->
                Button(
                    onClick = { onNavigateToReview(lesson) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(lesson)
                }
            }
        }
    }
}
