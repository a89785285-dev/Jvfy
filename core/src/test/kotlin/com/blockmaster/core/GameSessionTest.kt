package com.blockmaster.core

import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GameSessionTest {
    private fun makeSession(coins: Int = 100) =
        GameSession(factory = PieceFactory(Random(7)), initialCoins = coins)

    private fun placeFirstPiece(session: GameSession) {
        val index = session.pieces.indexOfFirst { it != null }
        check(index >= 0)
        check(session.place(index, 0, 0) != null)
    }

    @Test
    fun freeUndoRestoresBoardScoreAndCoinsAndConsumesFreeUndo() {
        val session = makeSession()
        val startingCoins = session.coins

        placeFirstPiece(session)
        assertTrue(!session.board.isEmpty())
        assertTrue(session.undo())

        assertTrue(session.board.isEmpty())
        assertEquals(0, session.score)
        assertEquals(startingCoins, session.coins)
        assertEquals(0, session.freeUndoCount())
    }

    @Test
    fun paidUndoRestoresMoveAndChargesTwentyCoins() {
        val session = makeSession(100)

        placeFirstPiece(session)
        assertTrue(session.undo()) // Consume the free undo.
        placeFirstPiece(session)
        assertTrue(session.undo())

        assertTrue(session.board.isEmpty())
        assertEquals(80, session.coins)
        assertEquals(0, session.freeUndoCount())
    }

    @Test
    fun paidUndoCannotUseCoinsEarnedByTheMoveBeingUndone() {
        val session = makeSession(19)

        placeFirstPiece(session)
        assertTrue(session.undo()) // Consume the free undo.
        placeFirstPiece(session)
        assertTrue(!session.undo())

        assertTrue(!session.board.isEmpty())
        assertEquals(19, session.coins)
    }
}
