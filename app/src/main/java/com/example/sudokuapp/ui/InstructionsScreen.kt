package com.example.sudokuapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sudokuapp.R
import com.example.sudokuapp.ui.theme.SudokuAppTheme

@Composable
fun InstructionsScreen(
    modifier: Modifier = Modifier
        .fillMaxSize()
        .padding(20.dp),
    backBtn: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "RULES",
            fontWeight = FontWeight.ExtraBold,
            style = MaterialTheme.typography.labelLarge,
            fontSize = 50.sp,
            modifier = Modifier
            .padding(top = 100.dp)
        )
        Spacer(modifier = Modifier.height(80.dp))
        Text(
            text = "Every row, column, and box should have all the numbers 1 through 9 once and only once.\nThere is only one solution to each puzzle.\nTo select a number, tap a box and select a number.\nTo remove a number, click the button again. \n If your input is obviously wrong (same number in row/column/box), it would be marked red. \nIf you have a skill issue, there are hints available to help you out.\nGood Luck!",
            fontSize = 22.sp,
            modifier = Modifier
                .padding(start = 30.dp, bottom = 50.dp,  end = 30.dp)

        )
        Button(
            onClick = backBtn,
            modifier = Modifier
                .height(40.dp)
                .align(Alignment.Start)
                .padding(start = 30.dp, end = 20.dp),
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
fun InstructionsPreview() {
    SudokuAppTheme {
        InstructionsScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            backBtn = {}
        )
    }
}