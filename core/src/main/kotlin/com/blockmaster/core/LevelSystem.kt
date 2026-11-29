package com.blockmaster.core

data class LevelGoal(val type: GoalType, val target: Int) {
    enum class GoalType { SCORE, ROWS, COLUMNS, LINES }
    fun label(): String = when(type) {
        GoalType.SCORE -> "Reach $target points"
        GoalType.ROWS -> "Clear $target rows"
        GoalType.COLUMNS -> "Clear $target columns"
        GoalType.LINES -> "Clear $target lines"
    }
}

data class PuzzleStage(val world: Int, val number: Int, val goal: LevelGoal, val seed: Int)

/** Persistent progression model: 100 stages per world, sequential unlock. */
class LevelProgress(worldCount: Int = 10) {
    val worlds = worldCount.coerceAtLeast(1)
    private val unlocked = IntArray(worlds) { if (it == 0) 1 else 0 }
    private val stars = HashMap<Pair<Int,Int>,Int>()
    fun unlockedStage(world: Int): Int = unlocked[world-1]
    fun isUnlocked(world: Int, stage: Int): Boolean =
        world in 1..worlds && stage in 1..100 && stage <= unlocked[world-1]
    fun complete(world: Int, stage: Int, earnedStars: Int) {
        require(isUnlocked(world,stage))
        stars[world to stage] = maxOf(stars[world to stage] ?: 0, earnedStars.coerceIn(1,3))
        if (stage < 100) unlocked[world-1] = maxOf(unlocked[world-1],stage+1)
        else if (world < worlds) unlocked[world] = maxOf(unlocked[world],1)
    }
    fun stars(world: Int, stage: Int) = stars[world to stage] ?: 0
    fun stage(world: Int, number: Int): PuzzleStage {
        require(world in 1..worlds && number in 1..100)
        val type = when ((number-1)%4) {
            0 -> LevelGoal.GoalType.ROWS
            1 -> LevelGoal.GoalType.COLUMNS
            2 -> LevelGoal.GoalType.LINES
            else -> LevelGoal.GoalType.SCORE
        }
        val target = when(type) {
            LevelGoal.GoalType.ROWS -> 1 + (number-1)/20
            LevelGoal.GoalType.COLUMNS -> 1 + (number-1)/20
            LevelGoal.GoalType.LINES -> 2 + (number-1)/15
            LevelGoal.GoalType.SCORE -> 250 * (1 + (number-1)/10)
        }
        return PuzzleStage(world,number,LevelGoal(type,target),world*1000+number)
    }
}
