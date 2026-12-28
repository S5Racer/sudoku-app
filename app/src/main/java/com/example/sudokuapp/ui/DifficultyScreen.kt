package com.example.sudokuapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.res.colorResource
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sudokuapp.R
import com.example.sudokuapp.ui.theme.SudokuAppTheme

@Composable
fun DifficultyScreen(modifier: Modifier = Modifier.fillMaxSize(),
                     easyBtn: () -> Unit,
                     mediumBtn: () -> Unit,
                     hardBtn: () -> Unit,
                     backBtn: () -> Unit,) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        Text(
            text = "Choose Difficulty:",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelLarge,
            fontSize = 40.sp,
            modifier = Modifier
                .padding(top = 100.dp, bottom = 100.dp)
        )
        Button(
            onClick = easyBtn,
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.easy),
                contentColor = Color.White
            ),
            border = BorderStroke(8.dp, Color.Black),
                    modifier = Modifier
                .width(300.dp)
                .height(100.dp)
        ) {
            Text(
                text = "Easy",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 40.sp
            )

        }
        Spacer(modifier = Modifier.height(15.dp))
        Button(
            onClick = mediumBtn,
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.medium),
                contentColor = Color.White
            ),
            border = BorderStroke(8.dp, Color.Black),
            modifier = Modifier
                .width(300.dp)
                .height(100.dp)
        ) {
            Text(
                text = "Medium",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 40.sp
            )

        }
        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = hardBtn,
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.hard),
                contentColor = Color.White
            ),
            border = BorderStroke(8.dp, Color.Black),
            modifier = Modifier
                .width(300.dp)
                .height(100.dp)
        ) {
            Text(
                text = "Hard",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 40.sp
            )

        }
        Spacer(modifier = Modifier.height(100.dp))

        Button(
            onClick = backBtn,
            modifier = Modifier
                .height(50.dp)
                .align(Alignment.Start)
                .padding(start = 30.dp, end = 20.dp, bottom = 10.dp),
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





@Preview(showBackground = true)
@Composable
fun DifficultyPreview() {
    SudokuAppTheme {
        DifficultyScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            easyBtn = {println(1)},
            mediumBtn = { println(1)},
            hardBtn = { println(1)},
            backBtn = {}
        )
    }
}