package com.blockmaster.core

import kotlin.random.Random

/** Weighted shape list ported from js/pieces.js, including the 5-cell and 3x3 entries. */
class PieceFactory(private val random: Random = Random.Default) {
    private val shapes = listOf(
        listOf("X"), listOf("X"),
        listOf("XX"), listOf("X","X"), listOf("XX"), listOf("X","X"),
        listOf("XXX"), listOf("X","X","X"),
        listOf("XXXX"), listOf("X","X","X","X"),
        listOf("XXXXX"), listOf("XXX","XXX","XXX"),
        listOf("XX","XX"), listOf("XX","XX"),
        listOf("X.","XX"), listOf(".X","XX"), listOf("XX","X."), listOf("XX",".X"),
        listOf("XXX","X.."), listOf("XXX","..X"), listOf("X..","XXX"), listOf("..X","XXX"),
        listOf("X.","XX","X."), listOf(".X","XX",".X"),
        listOf("XX.",".XX"), listOf(".XX","XX.")
    )
    private val colors = listOf("yellow","orange","sky","purple","green","pink")
    fun create(): Piece = Piece(shapes.random(random), colors.random(random))
    fun deal(): List<Piece> = List(3) { create() }
    fun fairDeal(board: Board): List<Piece> {
        repeat(30) {
            val set = deal()
            if (set.any(board::anyFit)) return set
        }

        // Keep the round playable whenever at least one board cell is empty.
        // A one-cell piece is guaranteed to fit in that case.
        val fallback = Piece(listOf("X"), colors.random(random))
        return listOf(fallback, create(), create())
    }
}
