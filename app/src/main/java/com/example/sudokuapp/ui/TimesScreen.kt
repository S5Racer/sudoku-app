package com.example.sudokuapp.ui

import androidx.annotation.ColorRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sudokuapp.R
import com.example.sudokuapp.data.SudokuUIState
import com.example.sudokuapp.ui.theme.SudokuAppTheme
import kotlinx.coroutines.flow.StateFlow


@Composable
fun TimesScreen(modifier: Modifier = Modifier.fillMaxSize(),
                backBtn: () -> Unit,
                sudokuUIStateFlow: StateFlow<SudokuUIState>
) {
    val sudokuUIState by sudokuUIStateFlow.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 15.dp, end = 15.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ){
        Text(
            text = "Fastest Times",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelLarge,
            fontSize = 40.sp,
            modifier = Modifier
                .padding(top = 100.dp, bottom = 70.dp)
        )

        val easyTime: String = sudokuUIState.easyScore?.let { formatTime(it) } ?: "N/A"
        val mediumTime: String = sudokuUIState.mediumScore?.let { formatTime(it) } ?: "N/A"
        val hardTime: String = sudokuUIState.hardScore?.let { formatTime(it) } ?: "N/A"
        Column(
            modifier = Modifier
                .padding(16.dp)) {
            TimeCard(difficulty = "Easy     ", time = easyTime, cardColor = colorResource(id = R.color.button1), textColor = Color.Black)
            TimeCard(difficulty = "Medium", time = mediumTime, cardColor = colorResource(id = R.color.button1), textColor = Color.White)
            TimeCard(difficulty = "Hard    ", time = hardTime, cardColor = colorResource(id = R.color.button1), textColor = Color.Black)
            Spacer(modifier = Modifier.height(100.dp))
            Button(
                onClick = backBtn,
                modifier = Modifier
                    .height(60.dp)
                    .align(Alignment.Start)
                    .padding(end = 20.dp, bottom = 10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.button1),
                    contentColor = Color.Black
                ),
                border = BorderStroke(4.dp, Color.Black),
            ) {
                Text(
                    text = "Back",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp
                )
            }
        }

    }
}
@Composable
fun TimeCard(difficulty: String, time: String, cardColor: Color, textColor: Color){
    Card(
        modifier = Modifier,
        colors = CardDefaults.cardColors(
            containerColor = cardColor,
            contentColor = textColor,
        ),
        border = BorderStroke(4.dp, Color.Black),
        ){
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(30.dp),
        ) {
            Text(
                text = difficulty,
                fontSize = 15.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(150.dp))
            Text(
                text = time,
                fontSize = 18.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }
    }
    Spacer(
        modifier = Modifier.height(30.dp)
    )
}
