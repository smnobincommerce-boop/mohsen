package com.example.leitnerbox.domain.usecase

import com.example.leitnerbox.data.repository.CardRepository
import com.example.leitnerbox.domain.model.Stats
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetStatsUseCase @Inject constructor(
    private val cardRepository: CardRepository
) {
    fun execute(): Flow<Stats> {
        return cardRepository.getStats()
    }
}
