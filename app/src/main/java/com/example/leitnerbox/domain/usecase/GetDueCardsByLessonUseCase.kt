package com.example.leitnerbox.domain.usecase

import com.example.leitnerbox.data.Card
import com.example.leitnerbox.data.repository.CardRepository
import kotlinx.coroutines.flow.Flow
import java.time.Instant
import javax.inject.Inject

class GetDueCardsByLessonUseCase @Inject constructor(
    private val cardRepository: CardRepository
) {
    fun execute(lessonTag: String): Flow<List<Card>> {
        return cardRepository.getDueCardsByLesson(Instant.now(), lessonTag)
    }
}
