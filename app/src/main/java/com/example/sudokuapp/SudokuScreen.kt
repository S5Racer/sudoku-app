package com.example.sudokuapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.sudokuapp.ui.OrderViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sudokuapp.data.SudokuDifficulty
import com.example.sudokuapp.ui.DevScreen
import com.example.sudokuapp.ui.DifficultyScreen
import com.example.sudokuapp.ui.IntroScreen
import com.example.sudokuapp.ui.GameScreen
import com.example.sudokuapp.ui.InstructionsScreen
import com.example.sudokuapp.ui.TimesScreen
import com.example.sudokuapp.ui.theme.SudokuAppTheme

enum class SudokuScreen {
    Intro,
    Times,
    Game,
    Dev,
    Difficulty,
    Instruction
}

@Composable
fun SudokuApp(
    viewModel: OrderViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
){
    Scaffold { innerPadding ->
        val uiState by viewModel.uiState.collectAsState()
        NavHost(
            navController = navController,
            startDestination = SudokuScreen.Intro.name,
            modifier = Modifier.padding(innerPadding)
        ){
            composable(route = SudokuScreen.Intro.name){
                IntroScreen(
                    startBtn = {
                        navController.navigate(SudokuScreen.Difficulty.name)
                    },
                    howToPlayBtn = {
                        navController.navigate(SudokuScreen.Instruction.name)
                                     },
                    fastestBtn = {navController.navigate(SudokuScreen.Times.name)},
                    devBtn = {navController.navigate(SudokuScreen.Dev.name)}
                )
            }
            composable(route = SudokuScreen.Times.name){
                TimesScreen(backBtn = {
                    navController.navigate(SudokuScreen.Intro.name)
                }, sudokuUIStateFlow = viewModel.uiState)

            }
            composable(route = SudokuScreen.Game.name){
                GameScreen(sudokuUIStateFlow = viewModel.uiState,
                    hintBtn = {
                        print("Clicked!")
                        viewModel.getHint()
                    },
                    homeBtn = {
                        navController.navigate(SudokuScreen.Intro.name)
                    },
                    newBtn = {
                        navController.navigate(SudokuScreen.Difficulty.name)
                    },
                    restartBtn = {
                        viewModel.restartBoard()
                    },
                    boxBtn = {row, col ->
                        if (!uiState.won) {
                            viewModel.setLoc(row, col)
                        }
                    },
                    buttonBtn = {num ->
                        if (!uiState.won) {
                            viewModel.changeVal(num)
                        }
                    },
                    ConfirmBtn = {
                        navController.navigate(SudokuScreen.Difficulty.name)
                        viewModel.changeWon()
                    },
                    TimesBtn = {
                        navController.navigate(SudokuScreen.Times.name)
                        viewModel.changeWon()
                    }

                )
            }
            composable(route = SudokuScreen.Dev.name){
                DevScreen(backBtn = {
                    navController.navigate(SudokuScreen.Intro.name)
                })
            }
            composable(route = SudokuScreen.Difficulty.name){
                DifficultyScreen(
                    easyBtn = {
                        viewModel.setCurDifficulty(SudokuDifficulty.EASY)
                        navController.navigate(SudokuScreen.Game.name)
                        viewModel.newBoard()
                        viewModel.startTimer()
                    },
                    mediumBtn = {
                        viewModel.setCurDifficulty(SudokuDifficulty.MEDIUM)
                        navController.navigate(SudokuScreen.Game.name)
                        viewModel.newBoard()
                        viewModel.startTimer()
                    },
                    hardBtn = {
                        viewModel.setCurDifficulty(SudokuDifficulty.HARD)
                        navController.navigate(SudokuScreen.Game.name)
                        viewModel.newBoard()
                        viewModel.startTimer()
                    },
                    backBtn = {
                        navController.navigate(SudokuScreen.Intro.name)
                    }
                )
            }
            composable(route = SudokuScreen.Instruction.name){
                InstructionsScreen(backBtn = {
                    navController.navigate(SudokuScreen.Intro.name)
                })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    SudokuAppTheme {
        SudokuApp()
    }

}