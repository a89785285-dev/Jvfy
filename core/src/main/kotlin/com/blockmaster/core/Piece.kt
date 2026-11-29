package com.blockmaster.core

data class Piece(
    val shape: List<String>,
    val color: String,
    val cells: List<Cell> = shape.flatMapIndexed { row, line ->
        line.mapIndexedNotNull { column, char ->
            if (char == 'X') Cell(row, column) else null
        }
    }
) {
    init {
        require(shape.isNotEmpty()) { "A piece must contain at least one row." }
        require(shape.all { it.length == shape.first().length }) { "Piece rows must have equal width." }
        require(cells.isNotEmpty()) { "A piece must contain at least one occupied cell." }
    }

    val rows: Int get() = shape.size
    val columns: Int get() = shape.first().length
}
