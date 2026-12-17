package com.example.wafer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

val gradient = Brush.verticalGradient(
    colors = listOf(
        Color(0xFF1AD5C9),
        Color(0xFF009688)
    )
)

@Composable
@Preview
fun WelcomeScreen(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(gradient)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome to Wafer!",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))
        ElevatedButton(onClick = { /* TODO: Add click action */ },
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = Color(0xFF08C7E0), // Button background
                contentColor = Color.White,          // Text / icon color
                disabledContainerColor = Color.LightGray,
                disabledContentColor = Color.DarkGray
            )) {
            Text(text = "Find small artists")

        }
    }
}