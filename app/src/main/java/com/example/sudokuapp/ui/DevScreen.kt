package com.example.sudokuapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sudokuapp.R
import com.example.sudokuapp.ui.theme.SudokuAppTheme

@Composable
fun DevScreen(modifier: Modifier = Modifier.fillMaxSize(), backBtn: () -> Unit){
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "About The Devs",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelLarge,
            fontSize = 40.sp,
            modifier = Modifier
                .padding(top = 100.dp, bottom = 50.dp)
        )
        Row(){
            DevItem(name = "Sai", aboutDev = "Designed the\nscreens")
            Spacer(modifier = Modifier.width(50.dp))
            DevItem(name = "Ryan", aboutDev = "Built the\nalgorithms")

        }
        Spacer(modifier = Modifier.height(150.dp))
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

@Composable
fun DevItem(name: String, aboutDev: String){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = name,
            fontWeight = FontWeight.Bold,
            fontSize = 40.sp
        )
        Text(
            modifier = Modifier.width(155.dp),
            text = aboutDev,
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,

            )

    }
}


@Preview(showBackground = true)
@Composable
fun DevPreview() {
    SudokuAppTheme {
        DevScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            backBtn = {}
        )
    }

}