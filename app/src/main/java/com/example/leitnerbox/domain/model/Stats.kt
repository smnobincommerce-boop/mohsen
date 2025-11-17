package com.example.leitnerbox.domain.model

data class Stats(
    val totalCards: Int,
    val cardsInBox: Map<Int, Int>
)
