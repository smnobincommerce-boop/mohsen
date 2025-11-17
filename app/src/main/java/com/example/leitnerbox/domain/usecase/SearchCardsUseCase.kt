package com.example.leitnerbox.domain.usecase

import com.example.leitnerbox.data.Card
import com.example.leitnerbox.data.repository.CardRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchCardsUseCase @Inject constructor(
    private val cardRepository: CardRepository
) {
    fun execute(query: String): Flow<List<Card>> {
        return cardRepository.searchCards(query)
    }
}
