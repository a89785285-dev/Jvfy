package com.blockmaster.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BoardTest {
    @Test
    fun boardStartsEmptyAndHas64Cells() {
        val board = Board()
        assertTrue(board.isEmpty())
        assertEquals(64, board.snapshot().sumOf { it.size })
    }

    @Test
    fun rejectsOutOfBoundsAndOccupiedPlacement() {
        val board = Board()
        val domino = Piece(listOf("XX"), "yellow")
        assertFalse(board.canPlace(domino, 0, 7))
        board.place(domino, 0, 0)
        assertFalse(board.canPlace(Piece(listOf("X"), "pink"), 0, 0))
    }

    @Test
    fun detectsAndClearsCompletedRow() {
        val board = Board()
        val saved = MutableList(Board.SIZE) { MutableList<String?>(Board.SIZE) { null } }
        for (column in 0 until Board.SIZE - 1) saved[3][column] = "blue"
        board.load(saved)
        board.place(Piece(listOf("X"), "pink"), 3, 7)

        val lines = board.fullLines()
        assertEquals(listOf(3), lines.rows)
        assertTrue(lines.columns.isEmpty())
        board.removeLines(lines)
        assertTrue((0 until Board.SIZE).all { board.colorAt(3, it) == null })
    }

    @Test
    fun simultaneousRowAndColumnIntersectionIsRemovedOnce() {
        val board = Board()
        val saved = MutableList(Board.SIZE) { MutableList<String?>(Board.SIZE) { null } }
        for (column in 0 until Board.SIZE) saved[2][column] = "yellow"
        for (row in 0 until Board.SIZE) saved[row][4] = "green"
        board.load(saved)

        val lines = board.fullLines()
        assertEquals(listOf(2), lines.rows)
        assertEquals(listOf(4), lines.columns)
        assertEquals(15, lines.cellIndexes().size)
        board.removeLines(lines)
        assertEquals(0, board.snapshot().sumOf { row -> row.count { it != null } })
    }

    @Test
    fun detectsWhenPieceFitsSomewhere() {
        val board = Board()
        assertTrue(board.anyFit(Piece(listOf("XX"), "orange")))
    }
}
