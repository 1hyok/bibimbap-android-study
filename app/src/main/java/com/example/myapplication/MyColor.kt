package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun MyColor(modifier: Modifier = Modifier) {
    var color by remember { mutableStateOf(Color.Green) }
//    color = Color.Green
//    val color = remember { mutableStateOf(Color.Red) }
//    color.value = Color.Green
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color)
    ) {
        Button(
            onClick = {
                color = Color.Blue
            },
        ) {
            Text(
                "버튼"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MyColorPreview() {
    MyColor()
}
