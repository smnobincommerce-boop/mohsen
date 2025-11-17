package com.example.leitnerbox.data.repository

import com.example.leitnerbox.data.Card
import com.example.leitnerbox.data.CardDao
import com.example.leitnerbox.domain.model.Stats
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.time.Instant

class CardRepositoryImpl(
    private val cardDao: CardDao
) : CardRepository {

    override suspend fun insertCard(card: Card): Long {
        return cardDao.insertCard(card)
    }

    override suspend fun insertCards(cards: List<Card>) {
        cardDao.insertCards(cards)
    }

    override suspend fun updateCard(card: Card) {
        cardDao.updateCard(card)
    }

    override suspend fun deleteCard(card: Card) {
        cardDao.deleteCard(card)
    }

    override suspend fun getCardById(id: Long): Card? {
        return cardDao.getCardById(id)
    }

    override fun getDueCards(today: Instant): Flow<List<Card>> {
        return cardDao.getDueCards(today)
    }

    override fun getAllCards(): Flow<List<Card>> {
        return cardDao.getAllCards()
    }

    override fun getDueCardsByLesson(today: Instant, lessonTag: String): Flow<List<Card>> {
        return cardDao.getDueCardsByLesson(today, lessonTag)
    }

    override fun searchCards(query: String): Flow<List<Card>> {
        return cardDao.searchCards(query)
    }

    override fun getAllLessonTags(): Flow<List<String>> {
        return cardDao.getAllLessonTags()
    }

    override fun getStats(): Flow<Stats> {
        return combine(
            cardDao.getTotalCardCount(),
            cardDao.getCardCountInBoxes()
        ) { totalCards, cardsInBoxList ->
            val cardsInBoxMap = cardsInBoxList.associate { it.leitnerBox to it.count }
            Stats(totalCards, cardsInBoxMap)
        }
    }
}
