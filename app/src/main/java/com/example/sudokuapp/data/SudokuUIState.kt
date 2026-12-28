package com.example.sudokuapp.data

data class SudokuUIState(
    // High Scores
    var easyScore: Long? = null,
    var mediumScore: Long? = null,
    var hardScore: Long? = null,

    var currentBoard: Array<IntArray>? = null,
    var solvedBoard: Array<IntArray>? = null,
    var originalBoard: Array<IntArray>? = null,

    var errorLoc: Pair<Int, Int>? = null,
    var timestart: Long = 0,
    var curtime: Long = 0,

    var curDifficulty: SudokuDifficulty? = null,

    var curLoc: Pair<Int, Int>? = null,
    var hintLoc: Triple<Int, Int, Int>? = null,
    var won: Boolean = false
)