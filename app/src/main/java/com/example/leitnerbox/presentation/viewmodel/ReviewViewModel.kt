package com.example.leitnerbox.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.leitnerbox.data.Card
import com.example.leitnerbox.data.repository.CardRepository
import com.example.leitnerbox.domain.usecase.GetDueCardsByLessonUseCase
import com.example.leitnerbox.domain.usecase.GetDueCardsUseCase
import com.example.leitnerbox.domain.usecase.UpdateCardLeitnerStateUseCase
import com.example.leitnerbox.presentation.tts.TtsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ReviewUiState(
    val cards: List<Card> = emptyList(),
    val currentCardIndex: Int = 0,
    val isLoading: Boolean = true
) {
    val currentCard: Card?
        get() = cards.getOrNull(currentCardIndex)
}

@HiltViewModel
class ReviewViewModel @Inject constructor(
    private val getDueCardsUseCase: GetDueCardsUseCase,
    private val getDueCardsByLessonUseCase: GetDueCardsByLessonUseCase,
    private val updateCardLeitnerStateUseCase: UpdateCardLeitnerStateUseCase,
    private val cardRepository: CardRepository,
    private val ttsManager: TtsManager,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val lessonTag: String? = savedStateHandle.get("lessonTag")
    private val _uiState = MutableStateFlow(ReviewUiState())
    val uiState: StateFlow<ReviewUiState> = _uiState.asStateFlow()

    val isLanguageMissing: StateFlow<Boolean> = ttsManager.isLanguageMissing

    init {
        loadDueCards()
    }

    private fun loadDueCards() {
        viewModelScope.launch {
            val cardsFlow = if (lessonTag == null) {
                getDueCardsUseCase.execute()
            } else {
                getDueCardsByLessonUseCase.execute(lessonTag)
            }
            cardsFlow.collect { dueCards ->
                _uiState.value = _uiState.value.copy(cards = dueCards, isLoading = false)
            }
        }
    }

    fun onAnswer(card: Card, knewIt: Boolean) {
        viewModelScope.launch {
            val updatedCard = updateCardLeitnerStateUseCase.execute(card, knewIt)
            cardRepository.updateCard(updatedCard)

            _uiState.value = _uiState.value.copy(
                currentCardIndex = _uiState.value.currentCardIndex + 1
            )
        }
    }

    fun onSpeakWord(word: String) {
        ttsManager.speak(word)
    }

    override fun onCleared() {
        super.onCleared()
        ttsManager.shutdown()
    }
}
