package com.example.leitnerbox.presentation.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.Button
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.leitnerbox.domain.usecase.ImportResult
import com.example.leitnerbox.presentation.viewmodel.ExportResult
import com.example.leitnerbox.presentation.viewmodel.ImportExportViewModel

@Composable
fun ImportExportScreen(
    viewModel: ImportExportViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val importResult by viewModel.importResult.collectAsState()
    val exportResult by viewModel.exportResult.collectAsState()

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            if (uri != null) {
                viewModel.onImport(uri)
            }
        }
    )

    LaunchedEffect(importResult) {
        importResult?.let {
            val message = when (it) {
                is ImportResult.Success -> "Successfully imported ${it.count} cards."
                is ImportResult.Error -> "Error importing cards: ${it.message}"
            }
            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
        }
    }

    LaunchedEffect(exportResult) {
        exportResult?.let {
            val message = when (it) {
                is ExportResult.Success -> "Successfully exported cards."
                is ExportResult.Error -> "Error exporting cards: ${it.message}"
            }
            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Import / Export") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(onClick = { importLauncher.launch("text/csv") }) {
                Text("Import from CSV")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { viewModel.onExport() }) {
                Text("Export to CSV")
            }
        }
    }
}
