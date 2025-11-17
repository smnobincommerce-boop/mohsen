package com.example.leitnerbox.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.Instant

@Entity(tableName = "cards")
data class Card(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val germanWord: String,
    val persianPronunciation: String,
    val persianMeaning: String,
    val germanExample: String,
    val persianSentenceMeaning: String,
    val lessonTag: String,

    // Leitner System Fields
    val leitnerBox: Int = 1, // Current box index (e.g., 1 to 7)
    val nextReviewAt: Instant, // Using java.time.Instant for precision

    // Timestamps
    val createdAt: Instant,
    val updatedAt: Instant
)
