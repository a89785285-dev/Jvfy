package com.blockmaster.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class NativeParityTest {
    @Test fun scoringMultiplierThresholdsMatchJavaScript() {
        assertEquals(1, Scoring.multiplier(0))
        assertEquals(1, Scoring.multiplier(499))
        assertEquals(2, Scoring.multiplier(500))
        assertEquals(2, Scoring.multiplier(1499))
        assertEquals(3, Scoring.multiplier(1500))
        assertEquals(4, Scoring.multiplier(3000))
        assertEquals(5, Scoring.multiplier(5000))
        assertEquals(6, Scoring.multiplier(8000))
    }

    @Test fun clearScoringUsesScoreAfterPlacementAndCombo() {
        assertEquals(200, Scoring.clear(1,1,0))
        assertEquals(500, Scoring.clear(2,1,0))
        assertEquals(850, Scoring.clear(3,2,0))
        assertEquals(1000, Scoring.clear(1,1,500))
    }

    @Test fun placementAndLineClearAreNativeBoardOperations() {
        val board = Board()
        val piece = Piece(listOf("X"), "sky")
        for (column in 1 until 8) {
            board.place(piece,0,column)
        }
        assertTrue(board.canPlace(piece,0,0))
        board.place(piece,0,0)
        val lines = board.fullLines()
        assertEquals(1,lines.count)
        board.removeLines(lines)
        assertTrue(board.snapshot()[0].all { it == null })
    }

    @Test fun worldProgressUnlocksSequentially() {
        val progress = LevelProgress(3)
        assertTrue(progress.isUnlocked(1,1))
        assertFalse(progress.isUnlocked(1,2))
        progress.complete(1,1,3)
        assertTrue(progress.isUnlocked(1,2))
        assertFalse(progress.isUnlocked(2,1))
        progress.complete(1,100,2)
        assertTrue(progress.isUnlocked(2,1))
        assertEquals(3,progress.stars(1,1))
    }

    @Test fun fairDealAlwaysHasAtLeastOnePlaceablePieceOnEmptyBoard() {
        val board = Board()
        repeat(100) {
            val pieces = PieceFactory().fairDeal(board)
            assertEquals(3,pieces.size)
            assertTrue(pieces.any(board::anyFit))
        }
    }
}
