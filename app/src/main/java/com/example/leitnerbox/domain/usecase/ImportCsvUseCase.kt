package com.example.leitnerbox.domain.usecase

import android.content.ContentResolver
import android.net.Uri
import com.example.leitnerbox.data.Card
import com.example.leitnerbox.data.repository.CardRepository
import com.opencsv.CSVReader
import java.io.InputStreamReader
import java.time.Instant

sealed class ImportResult {
    data class Success(val count: Int) : ImportResult()
    data class Error(val message: String) : ImportResult()
}

class ImportCsvUseCase(
    private val contentResolver: ContentResolver,
    private val cardRepository: CardRepository
) {
    suspend fun execute(uri: Uri): ImportResult {
        return try {
            val inputStream = contentResolver.openInputStream(uri)
            val reader = CSVReader(InputStreamReader(inputStream))
            val lines = reader.readAll()
            if (lines.isEmpty()) {
                return ImportResult.Error("Empty file")
            }

            val cardsToInsert = mutableListOf<Card>()
            val now = Instant.now()

            // Skip header row, start from index 1
            for (i in 1 until lines.size) {
                val row = lines[i]
                if (row.size != 6) {
                    return ImportResult.Error("Malformed row on line ${i + 1}")
                }
                try {
                    val card = Card(
                        germanWord = row[0],
                        persianPronunciation = row[1],
                        persianMeaning = row[2],
                        germanExample = row[3],
                        persianSentenceMeaning = row[4],
                        lessonTag = row[5],
                        leitnerBox = 1,
                        nextReviewAt = now,
                        createdAt = now,
                        updatedAt = now
                    )
                    cardsToInsert.add(card)
                } catch (e: Exception) {
                    return ImportResult.Error("Error parsing row on line ${i + 1}: ${e.message}")
                }
            }
            cardRepository.insertCards(cardsToInsert)
            ImportResult.Success(cardsToInsert.size)
        } catch (e: Exception) {
            ImportResult.Error(e.message ?: "An unknown error occurred")
        }
    }
}
