package com.example.leitnerbox.domain

object LeitnerConfig {
    const val MAX_BOX_INDEX = 7
    // Intervals in days for each box (index 0 is for box 1, etc.)
    val intervals: Map<Int, Long> = mapOf(
        1 to 1,
        2 to 2,
        3 to 4,
        4 to 8,
        5 to 16,
        6 to 32,
        7 to 64
    )
}
