package com.example.leitnerbox.domain.usecase

import com.example.leitnerbox.data.Card
import com.opencsv.CSVWriter
import java.io.StringWriter

class ExportCsvUseCase {
    fun execute(cards: List<Card>): String {
        val stringWriter = StringWriter()
        val csvWriter = CSVWriter(stringWriter)

        // Write header
        csvWriter.writeNext(arrayOf(
            "GermanWord",
            "PersianPronunciation",
            "PersianMeaning",
            "GermanExample",
            "PersianSentenceMeaning",
            "LessonTag"
        ))

        // Write data
        cards.forEach { card ->
            csvWriter.writeNext(arrayOf(
                card.germanWord,
                card.persianPronunciation,
                card.persianMeaning,
                card.germanExample,
                card.persianSentenceMeaning,
                card.lessonTag
            ))
        }

        return stringWriter.toString()
    }
}
