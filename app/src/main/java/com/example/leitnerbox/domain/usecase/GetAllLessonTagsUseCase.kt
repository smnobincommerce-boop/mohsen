package com.example.leitnerbox.domain.usecase

import com.example.leitnerbox.data.repository.CardRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllLessonTagsUseCase @Inject constructor(
    private val cardRepository: CardRepository
) {
    fun execute(): Flow<List<String>> {
        return cardRepository.getAllLessonTags()
    }
}
