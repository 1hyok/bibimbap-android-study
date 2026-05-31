package com.example.myapplication

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun NewName(
    modifier: Modifier = Modifier
) {
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(20.dp)
//            .background(color = Color.Green),
//        verticalArrangement = Arrangement.spacedBy(20.dp)
//    ) {
//        Text(
//            text = "정일혁",
//        )
//        Text(
//            text = "정일혁",
//        )
//        Text(
//            text = "정일혁",
//        )
//        Text(
//            text = "정일혁",
//        )
//        Text(
//            text = "정일혁",
//        )
//    }
//    Row(
////        horizontalArrangement = Arrangement.spacedBy(20.dp)
//    ) {
//        Text(
//            text = "정일혁",
//        )
//        Text(
//            text = "정일혁",
//        )
//        Text(
//            text = "정일혁",
//        )
//        Text(
//            text = "정일혁",
//        )
//        Text(
//            text = "정일혁",
//        )
//    }
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Text(
            text = "정일혁",
            modifier = Modifier.align(Alignment.CenterStart)
        )
        Text(
            text = "정일혁",
            modifier = Modifier.align(Alignment.Center)
        )
        Text(
            text = "정일혁",
            modifier = Modifier.align(Alignment.CenterEnd)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NewNamePreview() {
    NewName()
}