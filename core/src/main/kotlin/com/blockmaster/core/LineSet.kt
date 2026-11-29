package com.blockmaster.core

data class LineSet(
    val rows: List<Int>,
    val columns: List<Int>
) {
    val count: Int get() = rows.size + columns.size

    /**
     * Matches the original board's lineIndexes behavior: cells at row/column
     * intersections are included only once.
     */
    fun cellIndexes(boardSize: Int = Board.SIZE): Set<Int> = buildSet {
        rows.forEach { row -> repeat(boardSize) { column -> add(row * boardSize + column) } }
        columns.forEach { column -> repeat(boardSize) { row -> add(row * boardSize + column) } }
    }
}
