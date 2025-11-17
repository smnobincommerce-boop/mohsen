package com.example.leitnerbox.data

import androidx.room.*
import java.time.Instant
import kotlinx.coroutines.flow.Flow

@Dao
interface CardDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCard(card: Card): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCards(cards: List<Card>)

    @Update
    suspend fun updateCard(card: Card)

    @Delete
    suspend fun deleteCard(card: Card)

    @Query("SELECT * FROM cards WHERE id = :id")
    suspend fun getCardById(id: Long): Card?

    // For the main review session
    @Query("SELECT * FROM cards WHERE nextReviewAt <= :today")
    fun getDueCards(today: Instant): Flow<List<Card>>

    // For filtering by lesson during review
    @Query("SELECT * FROM cards WHERE nextReviewAt <= :today AND lessonTag = :lessonTag")
    fun getDueCardsByLesson(today: Instant, lessonTag: String): Flow<List<Card>>

    // For browsing all cards
    @Query("SELECT * FROM cards ORDER BY createdAt DESC")
    fun getAllCards(): Flow<List<Card>>

    // For searching
    @Query("SELECT * FROM cards WHERE germanWord LIKE '%' || :query || '%' OR persianMeaning LIKE '%' || :query || '%'")
    fun searchCards(query: String): Flow<List<Card>>

    // For stats and lesson list
    @Query("SELECT DISTINCT lessonTag FROM cards ORDER BY lessonTag ASC")
    fun getAllLessonTags(): Flow<List<String>>

    @Query("SELECT COUNT(*) FROM cards WHERE lessonTag = :lessonTag")
    suspend fun getCardCountForLesson(lessonTag: String): Int

    @Query("SELECT COUNT(*) FROM cards")
    fun getTotalCardCount(): Flow<Int>

    @Query("SELECT leitnerBox, COUNT(*) as count FROM cards GROUP BY leitnerBox")
    fun getCardCountInBoxes(): Flow<List<BoxCount>>
}
