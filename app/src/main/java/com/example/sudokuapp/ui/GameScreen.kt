package com.example.sudokuapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ThumbUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sudokuapp.R
import com.example.sudokuapp.data.SudokuUIState
import kotlinx.coroutines.flow.StateFlow


@Composable
fun GameScreen(
    modifier: Modifier = Modifier.fillMaxSize(),
    sudokuUIStateFlow: StateFlow<SudokuUIState>, // Pass the StateFlow
    hintBtn: () -> Unit,
    homeBtn: () -> Unit,
    newBtn: () -> Unit,
    restartBtn: () -> Unit,
    buttonBtn: (Int) -> Unit,
    boxBtn: (Int, Int) -> Unit,
    ConfirmBtn: () -> Unit,
    TimesBtn: () -> Unit,
) {
    // Collect the StateFlow
    val sudokuUIState by sudokuUIStateFlow.collectAsState()
    
    Spacer(modifier = modifier.height(40.dp))

    Column(
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.padding(start = 30.dp, end = 30.dp)
    ) {
        IconText(
            modifier = Modifier,
            icon = R.drawable.difficulty_removebg_preview,
            text = sudokuUIState.curDifficulty.toString()
        )
        IconText(
            modifier = Modifier,
            icon = R.drawable.timer,
            text = formatTime(sudokuUIState.curtime) // Format time for display
        )

        Row{
            IconText(modifier = Modifier, icon = R.drawable.lightbulb_removebg_preview, text = "Hints: ")
            Button(
                onClick = hintBtn,
                modifier = Modifier
                    .height(50.dp)
                    .padding(start = 30.dp, end = 20.dp, bottom = 5.dp, top = 5.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.easy),
                    contentColor = Color.White
                ),
                border = BorderStroke(3.dp, Color.Black),
                ) {
                Text(
                    text = "Hint",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp
                )
            }
        }
        if (sudokuUIState.won) { // checks if game was won to show WinDialog
            WinDialog(
                dialogTitle = "You Won!",
                dialogText = "Thanks for playing our game!",
                icon = Icons.Rounded.ThumbUp,
                ConfirmBtn = ConfirmBtn,
                TimesBtn = TimesBtn
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Box {
            Grid9x9(sudokuUIState = sudokuUIState, boxBtn = boxBtn)
        }
        Spacer(modifier = Modifier.height(20.dp))
        NumButtons(buttonBtn = buttonBtn)
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ){
            for (num  in 0 until 3) {
                val onclick = when(num){
                    0 -> { homeBtn }
                    1 -> { newBtn }
                    else -> { restartBtn }
                }
                Button(
                    onClick = onclick,
                    modifier = Modifier
                        .padding(7.dp)
                        .width(95.dp)
                        .height(40.dp),
                    border = BorderStroke(3.dp, Color.Black),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(141, 175, 255),
                        contentColor = Color.White
                    ),
                ) {
                    Text(
                        text = when(num){
                            0 -> "Home"
                            1 -> "New"
                            else -> "Restart"
                        },
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                }
            }
        }

    }
}

@Composable
fun IconText(modifier: Modifier, icon: Int, text: String){
    Row{
        Image(
            painter = painterResource(id = icon),
            contentDescription = null,
            modifier = Modifier
                .width(50.dp)
                .height(50.dp)


        )
        Text(
            text = text,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.padding(top = 15.dp, start = 10.dp),

        )
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun Grid9x9(sudokuUIState: SudokuUIState, boxBtn: (Int, Int) -> Unit) {
    var gridWidth by remember { mutableStateOf(0f) }
    var gridHeight by remember { mutableStateOf(0f) }

    Box(
        modifier = Modifier
            .height(351.dp)  // Set fixed size for grid
            .height(351.dp)
            .onGloballyPositioned { coordinates ->
                gridWidth = coordinates.size.width.toFloat()
                gridHeight = coordinates.size.height.toFloat()
            }
    ) {
        // The grid of sudoku cells
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            for (row in 0 until 9) { // 2D array of 81 boxes
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    for (col in 0 until 9) {
                        Box(
                            modifier = Modifier
                                .height(39.dp)
                                .width(39.dp)
                                .background(
                                    when {
                                        sudokuUIState.errorLoc?.first == row && sudokuUIState.errorLoc?.second == col -> {
                                            Color(255, 0, 0) // Error values
                                        }

                                        sudokuUIState.originalBoard
                                            ?.get(row)
                                            ?.get(col) != 0 -> {
                                            Color(141, 175, 255) // Original values
                                        }

                                        sudokuUIState.currentBoard
                                            ?.get(row)
                                            ?.get(col) != 0 -> {
                                            Color.White // User-modified values
                                        }

                                        sudokuUIState.hintLoc?.first == row && sudokuUIState.hintLoc?.second == col -> {
                                            Color(255, 255, 0) // Hint values
                                        }

                                        else -> {
                                            Color(100, 100, 100) // Empty cells
                                        }
                                    }
                                )
                                .clickable(onClick = { boxBtn(row, col) })
                        ) {
                            if (sudokuUIState.hintLoc?.first == row && sudokuUIState.hintLoc?.second == col) {
                                Text(
                                    text = sudokuUIState.solvedBoard?.get(row)?.get(col).toString(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 24.sp,
                                    color = Color.Green,
                                    modifier = Modifier.align(Alignment.Center)
                                )
                            } else if (sudokuUIState.currentBoard?.get(row)?.get(col) != 0) {
                                Text(
                                    text = sudokuUIState.currentBoard?.get(row)?.get(col).toString(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 24.sp,
                                    modifier = Modifier.align(Alignment.Center)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Canvas for drawing the grid lines
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cellWidth = gridWidth / 9
            val cellHeight = gridHeight / 9

            // Draw vertical lines
            for (i in 0..9) {
                val x = i * cellWidth
                drawLine(
                    color = Color.Black,
                    start = Offset(x, 0f),
                    end = Offset(x, gridHeight),
                    strokeWidth = if (i % 3 == 0) 15f else 8f, // Lines drawn for main grid
                    cap = StrokeCap.Round
                )
            }

            // Draw horizontal lines
            for (i in 0..9) {
                val y = i * cellHeight
                drawLine(
                    color = Color.Black,
                    start = Offset(0f, y),
                    end = Offset(gridWidth, y),
                    strokeWidth = if (i % 3 == 0) 15f else 8f,
                    cap = StrokeCap.Round
                )
            }
        }
    }
}

@Composable
fun NumButtons(buttonBtn: (Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var num = 1
        for (row in 0 until 3) {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                for (col in 0 until 3) {
                    val cur = num
                    Button(
                        onClick = { buttonBtn(cur) },
                        modifier = Modifier
                            .padding(5.dp)
                            .width(100.dp)
                            .height(40.dp),
                        border = BorderStroke(3.dp, Color.Black),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorResource(id = R.color.easy),
                            contentColor = Color.White
                        ),
                    ) {
                        Text(
                            text = num.toString(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        num++
                    }
                }
            }
        }
    }
}


@Composable
fun WinDialog(
    ConfirmBtn: () -> Unit = {},
    TimesBtn: () -> Unit = {},
    dialogTitle: String,
    dialogText: String,
    icon: ImageVector,
) {
    AlertDialog(
        icon = {
            Icon(
                icon,
                tint = colorResource(id = R.color.button1),
                contentDescription = "Example Icon")
        },
        title = {
            Text(
                text = dialogTitle,
                fontWeight = FontWeight.SemiBold
            )
        },
        text = {
            Text(
                text = dialogText,
            )
        },
        onDismissRequest = {
        },
        confirmButton = {
            TextButton(
                onClick = {
                    ConfirmBtn()
                }
            ) {
                Text("New Game")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    TimesBtn()
                }
            ) {
                Text("Fastest Times")
            }
        }
    )

}


fun formatTime(milliseconds: Long): String {
    val seconds = (milliseconds / 1000) % 60
    val minutes = (milliseconds / (1000 * 60)) % 60
    val hours = (milliseconds / (1000 * 60 * 60))
    return String.format("%02d:%02d:%02d", hours, minutes, seconds)
}

