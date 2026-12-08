package com.blockmaster.core

data class GameSnapshot(
    val grid: List<List<String?>>,
    val score: Int,
    val combo: Int,
    val pieces: List<Piece?>,
    val freeUndo: Int,
    val freeShuffle: Int,
    val coins: Int
)

data class MoveResult(
    val placedCells: List<Int>,
    val clearedLines: Int,
    val points: Int,
    val coinsEarned: Int,
    val perfect: Boolean,
    val gameOver: Boolean,
    val clearedRows: Int = 0,
    val clearedColumns: Int = 0
)

/** Classic rules ported from executable js/game.js and js/rewards.js. */
class GameSession(
    private val factory: PieceFactory = PieceFactory(),
    initialCoins: Int = 0
) {
    val board = Board()
    var score: Int = 0; private set
    var best: Int = 0; private set
    var coins: Int = initialCoins.coerceAtLeast(0); private set
    var combo: Int = 0; private set
    var pieces: List<Piece?> = factory.fairDeal(board); private set
    private var freeUndo = 1
    private var freeShuffle = 1
    private var snapshot: GameSnapshot? = null

    fun setBest(value: Int) { best = value.coerceAtLeast(0) }
    fun restart() {
        board.reset(); score = 0; combo = 0
        freeUndo = 1; freeShuffle = 1; snapshot = null
        pieces = factory.fairDeal(board)
    }
    fun canUndo(): Boolean = snapshot != null
    fun undo(): Boolean {
        val saved = snapshot ?: return false
        val useFreeUndo = freeUndo > 0
        // Do not let coins earned by the move being undone pay for the undo.
        if (!useFreeUndo && saved.coins < 20) return false

        board.load(saved.grid)
        score = saved.score
        combo = saved.combo
        pieces = saved.pieces
        freeUndo = (saved.freeUndo - if (useFreeUndo) 1 else 0).coerceAtLeast(0)
        freeShuffle = saved.freeShuffle
        coins = (saved.coins - if (useFreeUndo) 0 else 20).coerceAtLeast(0)
        snapshot = null
        return true
    }
    fun shuffle(): Boolean {
        if (freeShuffle > 0) freeShuffle-- else {
            if (coins < 30) return false
            coins -= 30
        }
        snapshot = null
        pieces = factory.fairDeal(board)
        return true
    }
    fun place(pieceIndex: Int, row: Int, column: Int): MoveResult? {
        if (pieceIndex !in pieces.indices) return null
        val piece = pieces[pieceIndex] ?: return null
        if (!board.canPlace(piece,row,column)) return null
        snapshot = GameSnapshot(board.snapshot(),score,combo,pieces.toList(),freeUndo,freeShuffle,coins)
        val placed = board.place(piece,row,column)
        pieces = pieces.toMutableList().also { it[pieceIndex] = null }
        val placementPoints = Scoring.placement(piece.cells.size,score)
        score += placementPoints
        if (score > best) best = score
        val lines = board.fullLines()
        var gained = 0
        var earned = 0
        var perfect = false
        if (lines.count == 0) combo = 0 else {
            combo++
            gained = Scoring.clear(lines.count,combo,score)
            earned = lines.count
            coins += earned
            board.removeLines(lines)
            perfect = board.isEmpty()
            if (perfect) gained += Scoring.perfect(score)
            score += gained
        }
        if (pieces.all { it == null }) pieces = factory.fairDeal(board)
        val over = pieces.filterNotNull().none(board::anyFit)
        return MoveResult(placed, lines.count, placementPoints + gained, earned, perfect, over, lines.rows.size, lines.columns.size)
    }
    fun endRoundReward(): Int {
        val earned = score / 5
        coins += earned
        return earned
    }
    fun snapshot(): GameSnapshot = GameSnapshot(board.snapshot(),score,combo,pieces.toList(),freeUndo,freeShuffle,coins)
    fun restore(s: GameSnapshot) {
        board.load(s.grid); score=s.score; combo=s.combo; pieces=s.pieces.toList()
        freeUndo=s.freeUndo; freeShuffle=s.freeShuffle; coins=s.coins
        if (score > best) best=score
    }
    fun freeUndoCount() = freeUndo
    fun freeShuffleCount() = freeShuffle
}
