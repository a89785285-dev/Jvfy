package com.blockmaster.core

/**
 * Platform-independent port of the deterministic rules in the original js/board.js.
 * Rendering, drag geometry, and animation state intentionally live outside this class.
 */
class Board private constructor(
    private val cells: Array<Array<String?>>
) {
    constructor() : this(Array(SIZE) { arrayOfNulls(SIZE) })

    fun reset() {
        for (row in 0 until SIZE) cells[row].fill(null)
    }

    fun colorAt(row: Int, column: Int): String? {
        requireInside(row, column)
        return cells[row][column]
    }

    fun snapshot(): List<List<String?>> = cells.map { it.toList() }

    fun load(saved: List<List<String?>>) {
        require(saved.size == SIZE && saved.all { it.size == SIZE }) {
            "Saved board must be exactly 8×8."
        }
        saved.forEachIndexed { row, values ->
            values.forEachIndexed { column, value -> cells[row][column] = value }
        }
    }

    fun canPlace(piece: Piece, row: Int, column: Int): Boolean =
        piece.cells.all { offset ->
            val targetRow = row + offset.row
            val targetColumn = column + offset.column
            targetRow in 0 until SIZE &&
                targetColumn in 0 until SIZE &&
                cells[targetRow][targetColumn] == null
        }

    fun anyFit(piece: Piece): Boolean {
        for (row in 0 until SIZE) {
            for (column in 0 until SIZE) {
                if (canPlace(piece, row, column)) return true
            }
        }
        return false
    }

    /** Caller must check canPlace first, just as the original game loop does. */
    fun place(piece: Piece, row: Int, column: Int): List<Int> {
        require(canPlace(piece, row, column)) { "Piece cannot be placed at ($row, $column)." }
        return piece.cells.map { offset ->
            val targetRow = row + offset.row
            val targetColumn = column + offset.column
            cells[targetRow][targetColumn] = piece.color
            targetRow * SIZE + targetColumn
        }
    }

    fun fullLines(): LineSet {
        val fullRows = (0 until SIZE).filter { row ->
            (0 until SIZE).all { column -> cells[row][column] != null }
        }
        val fullColumns = (0 until SIZE).filter { column ->
            (0 until SIZE).all { row -> cells[row][column] != null }
        }
        return LineSet(fullRows, fullColumns)
    }

    fun removeLines(lines: LineSet) {
        lines.cellIndexes(SIZE).forEach { index ->
            cells[index / SIZE][index % SIZE] = null
        }
    }

    fun isEmpty(): Boolean = cells.all { row -> row.all { it == null } }

    private fun requireInside(row: Int, column: Int) {
        require(row in 0 until SIZE && column in 0 until SIZE) {
            "Cell ($row, $column) is outside the 8×8 board."
        }
    }

    companion object {
        const val SIZE = 8
    }
}
