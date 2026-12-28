import kotlin.random.Random
import kotlin.system.measureTimeMillis

class Sudoku(val size: Int = 9) {

    private val board: Array<IntArray> = Array(size) { IntArray(size) { 0 } }
    private val timeoutMillis: Long = 2000 // 2 seconds timeout

    // Function to generate a full solved Sudoku board
    fun generateFullBoard(): Array<IntArray> {
        // Clear the last game's board first, or the same solution is generated again
        board.forEach { it.fill(0) }
        val timeTaken = measureTimeMillis {
            fillBoard(board)
        }
        if (timeTaken > timeoutMillis) {
            println("Generation timed out. Returning partial solution.")
        }
        return board
    }

    // Function to fill the board recursively
    private fun fillBoard(board: Array<IntArray>, row: Int = 0, col: Int = 0): Boolean {
        if (row == size) return true
        if (col == size) return fillBoard(board, row + 1, 0)

        val nums = (1..size).toList().shuffled() // Randomized numbers for each cell
        for (num in nums) {
            if (isSafe(board, row, col, num)) {
                board[row][col] = num
                if (fillBoard(board, row, col + 1)) return true
                board[row][col] = 0 // backtrack
            }
        }
        return false
    }

    // Check if it's safe to place the number in the given position
    fun isSafe(board: Array<IntArray>, row: Int, col: Int, num: Int): Boolean {

        // Check the row and column
        for (i in 0 until board.size) {
            if (board[row][i] == num && i != col) {
                return false
            }
            if (board[i][col] == num && i != row) {
                return false
            }
        }

        // Check the 3x3 subgrid
        val startRow = (row / 3) * 3
        val startCol = (col / 3) * 3
        for (i in startRow until startRow + 3) {
            for (j in startCol until startCol + 3) {
                if (board[i][j] == num && i != row && j != col) {
                    return false
                }
            }
        }

        return true
    }


    // Function to remove numbers to create a puzzle with a timeout
    fun createPuzzle(numberOfEmptyCells:Int): Array<IntArray> {
        val puzzleBoard = Array(size) { board[it].clone() }
        val numberOfEmptyCells = numberOfEmptyCells // Number of empty cells in the puzzle
        var attempts = 0
        val maxAttempts = 100 // Maximum attempts to remove cells

        val timeTaken = measureTimeMillis {
            var removedCells = 0

            while (removedCells < numberOfEmptyCells && attempts < maxAttempts) {
                val row = Random.nextInt(0, size)
                val col = Random.nextInt(0, size)

                if (puzzleBoard[row][col] != 0) {
                    val backup = puzzleBoard[row][col]
                    puzzleBoard[row][col] = 0
                    if (hasUniqueSolution(puzzleBoard)) {
                        removedCells++
                    } else {
                        puzzleBoard[row][col] = backup
                    }
                    attempts++
                }
            }
        }

        if (timeTaken > timeoutMillis) {
            println("Puzzle creation timed out. Returning current puzzle.")
        }

        return puzzleBoard
    }

    // Check if a board has a unique solution
    private fun hasUniqueSolution(board: Array<IntArray>): Boolean {
        val solutions = mutableListOf<Array<IntArray>>()
        solve(board, solutions)
        return solutions.size == 1
    }

    // Solve the Sudoku board and store solutions
    fun solve(board: Array<IntArray>, solutions: MutableList<Array<IntArray>>, row: Int = 0, col: Int = 0) {
        if (row == size) {
            solutions.add(board.map { it.clone() }.toTypedArray())
            return
        }
        if (col == size) return solve(board, solutions, row + 1, 0)

        if (board[row][col] != 0) return solve(board, solutions, row, col + 1)

        for (num in 1..size) {
            if (isSafe(board, row, col, num)) {
                board[row][col] = num
                solve(board, solutions, row, col + 1)
                board[row][col] = 0 // backtrack
            }
        }
    }

    // Utility function to print the board
    fun printBoard(board: Array<IntArray>) {
        for (row in board) {
            println(row.joinToString(" ") { if (it == 0) "." else it.toString() })
        }
    }


    fun getHint(board: Array<IntArray>, solvedboard: Array<IntArray>): Triple<Int, Int, Int> {
        // if board is already fully sovled, return -1, -1, -1 else return a random error location, else return a random empty location

        val emptyCells = mutableListOf<Triple<Int, Int, Int>>()
        val errorCells = mutableListOf<Triple<Int, Int, Int>>()

        for (i in 0 until size) {
            for (j in 0 until size) {
                if (board[i][j] == 0) {
                    emptyCells.add(Triple(i, j, solvedboard[i][j]))
                } else if (board[i][j] != solvedboard[i][j]) {
                    errorCells.add(Triple(i, j, solvedboard[i][j]))
                }
            }
        }

        return if (errorCells.isNotEmpty()) {
            errorCells.random()
        } else if (emptyCells.isNotEmpty()) {
            emptyCells.random()
        } else {
            Triple(-1, -1, -1)
        }
    }
}

fun main() {
    val sudoku = Sudoku()

    // Generate a full solved board with a timeout
    val fullBoard = sudoku.generateFullBoard()
    println("Full Solved Sudoku Board:")
    sudoku.printBoard(fullBoard)

    // Create a puzzle with some cells empty and a timeout
    val puzzle = sudoku.createPuzzle(35)
    println("\nSudoku Puzzle with Holes:")
    sudoku.printBoard(puzzle)

    // Solve the puzzle to show hints
    val solutions = mutableListOf<Array<IntArray>>()
    sudoku.solve(puzzle, solutions)
    println("\nSolution for the Puzzle:")
    sudoku.printBoard(solutions.first())
}
