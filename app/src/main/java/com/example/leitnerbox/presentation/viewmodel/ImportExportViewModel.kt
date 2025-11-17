package com.example.leitnerbox.presentation.viewmodel

import android.content.ContentResolver
import android.content.ContentValues
import android.net.Uri
import android.os.Environment
import android.provider.MediaStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.leitnerbox.data.repository.CardRepository
import com.example.leitnerbox.domain.usecase.ExportCsvUseCase
import com.example.leitnerbox.domain.usecase.ImportCsvUseCase
import com.example.leitnerbox.domain.usecase.ImportResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.io.OutputStream
import javax.inject.Inject

@HiltViewModel
class ImportExportViewModel @Inject constructor(
    private val importCsvUseCase: ImportCsvUseCase,
    private val exportCsvUseCase: ExportCsvUseCase,
    private val cardRepository: CardRepository,
    private val contentResolver: ContentResolver
) : ViewModel() {

    private val _importResult = MutableStateFlow<ImportResult?>(null)
    val importResult: StateFlow<ImportResult?> = _importResult.asStateFlow()

    fun onImport(uri: Uri) {
        viewModelScope.launch {
            _importResult.value = importCsvUseCase.execute(uri)
        }
    }

    fun onExport() {
        viewModelScope.launch {
            val cards = cardRepository.getAllCards().first()
            val csv = exportCsvUseCase.execute(cards)

            val fileName = "leitnerbox_export_${System.currentTimeMillis()}.csv"
            val contentValues = ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                put(MediaStore.MediaColumns.MIME_TYPE, "text/csv")
                put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
            }

            val uri = contentResolver.insert(MediaStore.Files.getContentUri("external"), contentValues)
            uri?.let {
                val outputStream: OutputStream? = contentResolver.openOutputStream(it)
                outputStream?.use { stream ->
                    stream.write(csv.toByteArray())
                }
            }
        }
    }
}
