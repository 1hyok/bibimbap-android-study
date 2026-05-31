package com.example.myapplication

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Suppress("ktlint:standard:function-naming")
@Composable
fun MyTextField(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("sdfsdf") }
    TextField(
        value = text,
//        onValueChange = { input ->
        onValueChange = {
//            text = input
            text = it
        },
    )


}

@Suppress("ktlint:standard:function-naming")
@Preview(showBackground = true)
@Composable
private fun MyTextFieldPreview() {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        MyTextField()
    }
}
