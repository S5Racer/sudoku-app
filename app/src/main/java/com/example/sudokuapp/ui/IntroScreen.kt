package com.example.sudokuapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.input.nestedscroll.nestedScrollModifierNode
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sudokuapp.R
import com.example.sudokuapp.ui.theme.SudokuAppTheme

@Composable
fun IntroScreen(
    modifier: Modifier = Modifier.fillMaxSize(),
    startBtn: () -> Unit,
    howToPlayBtn: () -> Unit,
    fastestBtn: () -> Unit,
    devBtn: () -> Unit,
){

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Spacer(modifier = Modifier.height(120.dp))
        Text(
            text = stringResource(R.string.intro_main_text),
            fontWeight = FontWeight.ExtraBold,
            style = MaterialTheme.typography.labelLarge,
            fontSize = 60.sp
        )
        Spacer(modifier = Modifier.height(140.dp))
        Button(
            onClick = startBtn,
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.button1),
                contentColor = Color.Black
            ),
            border = BorderStroke(4.dp, Color.Black),
            modifier = Modifier
                    .width(300.dp)
                    .height(100.dp)
        ) {
            Text(
                text = "START!",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 35.sp
            )
        }
        Button(
            onClick = howToPlayBtn,
            modifier = Modifier
                .width(300.dp)
                .height(75.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.easy),
                contentColor = Color.White
            ),
            border = BorderStroke(4.dp, Color.Black),

        ) {
            Text(
                text = "How To Play",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 25.sp
            )

        }
        Button(
            onClick = fastestBtn,
            modifier = Modifier
                .width(300.dp)
                .height(75.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.easy),
                contentColor = Color.White
            ),
            border = BorderStroke(4.dp, Color.Black),
        ) {
            Text(
                text = "Fastest Times",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 25.sp
            )

        }
        Button(
            onClick = devBtn,
            modifier = Modifier
                .width(300.dp)
                .height(75.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.easy),
                contentColor = Color.White
            ),
            border = BorderStroke(4.dp, Color.Black),
        ) {
            Text(
                text = "About the Devs",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 25.sp
            )

        }
        Spacer(modifier = Modifier.height(50.dp))
        Text(
            text = "©Copyright 2024",
            color = Color.Gray,
            style = MaterialTheme.typography.labelLarge,
            fontSize = 20.sp,
            modifier = Modifier
                .padding(20.dp)
            )

    }

}

@Preview(showBackground = true)
@Composable
fun IntroPreview() {
    SudokuAppTheme {
        IntroScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            startBtn = {println(1)},
            howToPlayBtn = {println(1)},
            fastestBtn = {println(1)},
            devBtn = {println(1)}
        )
    }
}
