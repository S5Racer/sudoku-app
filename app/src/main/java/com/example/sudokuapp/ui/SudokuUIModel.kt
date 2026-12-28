package com.example.sudokuapp.ui

import Sudoku
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sudokuapp.data.SudokuDifficulty
import com.example.sudokuapp.data.SudokuUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicBoolean

class OrderViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SudokuUIState())
    val uiState: StateFlow<SudokuUIState> = _uiState
    val sudoku = Sudoku()
    private var timerJob: Job? = null
    private val isTimerRunning = AtomicBoolean(false)

    fun setEasyScore(score: Long) {
        if (score < (_uiState.value.easyScore ?: 10000000)) {
            _uiState.value.easyScore = score
        }
    }

    fun setMediumScore(score: Long) {
        if (score < (_uiState.value.mediumScore ?: 10000000)) {
            _uiState.value.mediumScore = score
        }
    }

    fun setHardScore(score: Long) {
        if (score < (_uiState.value.hardScore ?: 10000000)) {
            _uiState.value.hardScore = score
        }
    }



    fun setCurDifficulty(difficulty: SudokuDifficulty) {
        _uiState.value.curDifficulty = difficulty
        _uiState.value.won = false
    }

    fun newBoard() {
        _uiState.value.solvedBoard = sudoku.generateFullBoard()
        _uiState.value.originalBoard = when (_uiState.value.curDifficulty) {
            SudokuDifficulty.EASY -> sudoku.createPuzzle(35)
            SudokuDifficulty.MEDIUM -> sudoku.createPuzzle(45)
            SudokuDifficulty.HARD -> sudoku.createPuzzle(55)
            null -> sudoku.createPuzzle(55)
        }
        _uiState.value = _uiState.value.copy(
            currentBoard = _uiState.value.originalBoard?.map { row ->
                row.copyOf() // Correctly copies each IntArray
            }?.toTypedArray() // Converts the List<IntArray> to Array<IntArray>
        )


        _uiState.value.errorLoc = null
        _uiState.value.hintLoc = null
        _uiState.value.curLoc = null
        _uiState.value.won = false

        resetTime()
    }

    fun restartBoard() {
        _uiState.value = _uiState.value.copy(
            currentBoard = _uiState.value.originalBoard?.map { row ->
                row.copyOf() // Correctly copies each IntArray
            }?.toTypedArray() // Converts the List<IntArray> to Array<IntArray>
        )


        _uiState.value.errorLoc = null
        _uiState.value.hintLoc = null
        _uiState.value.curLoc = null
        _uiState.value.won = false
    }

    fun updateCurrentBoard(row: Int, col: Int, value: Int) {

        // if the value is the exact same as the current value, (and it's not on original board), zero it
        if (_uiState.value.currentBoard?.get(row)?.get(col) == value && _uiState.value.originalBoard?.get(row)?.get(col) == 0) {
            _uiState.value.currentBoard?.get(row)?.set(col, 0)
            // if error location is the same as the current location, remove the error
            print(_uiState.value.errorLoc)
            print(Pair(row, col))
            if (_uiState.value.errorLoc?.first == row && _uiState.value.errorLoc?.second == col) {
                print("uyp yup")
                _uiState.value.errorLoc = null
                print(_uiState.value.errorLoc)
            }
            return
        }

        _uiState.value.currentBoard?.get(row)?.set(col, value)

        if (value != 0) {
            if (!sudoku.isSafe(_uiState.value.currentBoard!!, row, col, value)) {
                _uiState.value.errorLoc = Pair(row, col)
            } else {
                _uiState.value.errorLoc = null
            }
        }
    }

    fun setLoc(x: Int, y: Int) {
        _uiState.value.curLoc = Pair(x, y)
    }

    fun changeVal(value: Int) {
        val originalBoard = _uiState.value.originalBoard!!
        val curLoc = _uiState.value.curLoc!!


        if (originalBoard[curLoc.first][curLoc.second] != 0) {
            return
        }
        if (_uiState.value.errorLoc != null && curLoc != _uiState.value.errorLoc) {
            //turn to error to 0, update normally
            updateCurrentBoard(_uiState.value.errorLoc!!.first, _uiState.value.errorLoc!!.second, 0)
        }
        updateCurrentBoard(curLoc.first, curLoc.second, value)

        if (curLoc.first == _uiState.value.hintLoc?.first && curLoc.second == _uiState.value.hintLoc?.second) {
            _uiState.value.hintLoc = null
        }

        if (value != 0) {
            if (!sudoku.isSafe(_uiState.value.currentBoard!!, curLoc.first, curLoc.second, value)) {
                _uiState.value.errorLoc = curLoc
            } else {
                _uiState.value.errorLoc = null
            }
        }
        if (wonGame()) {
            _uiState.value.won = true
            // pause for 1 second to show the last number
            viewModelScope.launch {
                wonEffect()
            }
        }
    }

    suspend fun wonEffect() {
        delay(1000)
        stopTimer()
        _uiState.update { it.copy(won = true) }
        when (_uiState.value.curDifficulty) {
            SudokuDifficulty.EASY -> setEasyScore(_uiState.value.curtime)
            SudokuDifficulty.MEDIUM -> setMediumScore(_uiState.value.curtime)
            SudokuDifficulty.HARD -> setHardScore(_uiState.value.curtime)
            null -> print("Error")
        }
        println("Won")
    }

    fun getHint() {
        val hint = sudoku.getHint(_uiState.value.currentBoard!!, _uiState.value.solvedBoard!!)
        _uiState.value.hintLoc = Triple(hint.first, hint.second, hint.third)
        print(_uiState.value.hintLoc)
    }

    fun wonGame(): Boolean {
        return _uiState.value.currentBoard!!.contentDeepEquals(_uiState.value.solvedBoard!!)
    }

    fun changeWon() {
        _uiState.value.won = false
    }

    fun startTimer() {
        if (isTimerRunning.get()) return
        _uiState.value = _uiState.value.copy(timestart = System.currentTimeMillis())
        isTimerRunning.set(true)

        viewModelScope.launch(Dispatchers.Main) {
            while (isTimerRunning.get()) {
                _uiState.value = _uiState.value.copy(
                    curtime = System.currentTimeMillis() - _uiState.value.timestart
                )
                delay(100)
            }
        }
    }

    fun stopTimer() {
        isTimerRunning.set(false)
        timerJob?.cancel()
    }

    fun resetTime() {
        stopTimer()
        _uiState.value = _uiState.value.copy(curtime = 0)
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }

    fun clearState() {
        _uiState.value = SudokuUIState()
    }

    fun updateState(update: SudokuUIState.() -> SudokuUIState) {
        _uiState.value = _uiState.value.update()
    }
}
