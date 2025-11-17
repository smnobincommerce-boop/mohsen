package com.example.leitnerbox.domain.usecase

import com.example.leitnerbox.data.Card
import com.example.leitnerbox.data.repository.CardRepository
import kotlinx.coroutines.flow.Flow
import java.time.Instant

class GetDueCardsUseCase(
    private val cardRepository: CardRepository
) {
    fun execute(): Flow<List<Card>> {
        return cardRepository.getDueCards(Instant.now())
    }
}
