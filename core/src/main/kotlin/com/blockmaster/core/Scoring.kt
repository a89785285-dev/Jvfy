package com.blockmaster.core

/** Exact port of the executable js/scoring.js. */
object Scoring {
    private val tiers = listOf(8000 to 6, 5000 to 5, 3000 to 4, 1500 to 3, 500 to 2, 0 to 1)
    fun multiplier(score: Int): Int = tiers.first { score >= it.first }.second
    fun placement(cellCount: Int, score: Int): Int = cellCount.coerceAtLeast(0) * multiplier(score)
    fun clear(lines: Int, combo: Int, score: Int): Int {
        if (lines <= 0) return 0
        val base = 200 * lines + 100 * (lines - 1).coerceAtLeast(0) + 50 * (combo - 1).coerceAtLeast(0)
        return base * multiplier(score)
    }
    fun perfect(score: Int): Int = 300 * multiplier(score)
}
