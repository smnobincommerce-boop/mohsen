package com.example.leitnerbox.data.repository

import com.example.leitnerbox.data.Card
import com.example.leitnerbox.domain.model.Stats
import kotlinx.coroutines.flow.Flow
import java.time.Instant

interface CardRepository {
    suspend fun insertCard(card: Card): Long
    suspend fun insertCards(cards: List<Card>)
    suspend fun updateCard(card: Card)
    suspend fun deleteCard(card: Card)
    suspend fun getCardById(id: Long): Card?
    fun getDueCards(today: Instant): Flow<List<Card>>
    fun getDueCardsByLesson(today: Instant, lessonTag: String): Flow<List<Card>>
    fun getAllCards(): Flow<List<Card>>
    fun searchCards(query: String): Flow<List<Card>>
    fun getAllLessonTags(): Flow<List<String>>
    fun getStats(): Flow<Stats>
}
