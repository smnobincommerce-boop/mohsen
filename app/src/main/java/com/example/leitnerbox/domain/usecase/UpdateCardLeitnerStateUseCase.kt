package com.example.leitnerbox.domain.usecase

import com.example.leitnerbox.data.Card
import com.example.leitnerbox.domain.LeitnerConfig
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime

class UpdateCardLeitnerStateUseCase {

    fun execute(card: Card, knewIt: Boolean): Card {
        val now = ZonedDateTime.now(ZoneId.systemDefault())

        return if (knewIt) {
            // Move to the next box
            val newBox = (card.leitnerBox + 1).coerceAtMost(LeitnerConfig.MAX_BOX_INDEX)
            val intervalDays = LeitnerConfig.intervals[newBox] ?: 1
            val nextReviewDate = now.plusDays(intervalDays).toInstant()

            card.copy(
                leitnerBox = newBox,
                nextReviewAt = nextReviewDate,
                updatedAt = now.toInstant()
            )
        } else {
            // Move back to the first box
            val nextReviewDate = now.toInstant() // Review again today
            card.copy(
                leitnerBox = 1,
                nextReviewAt = nextReviewDate,
                updatedAt = now.toInstant()
            )
        }
    }
}
