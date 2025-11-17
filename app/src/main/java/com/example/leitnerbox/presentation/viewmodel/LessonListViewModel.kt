package com.example.leitnerbox.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.leitnerbox.domain.usecase.GetAllLessonTagsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class LessonListViewModel @Inject constructor(
    getAllLessonTagsUseCase: GetAllLessonTagsUseCase
) : ViewModel() {

    val lessons: StateFlow<List<String>> = getAllLessonTagsUseCase.execute()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
