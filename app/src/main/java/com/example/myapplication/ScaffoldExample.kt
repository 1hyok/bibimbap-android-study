package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

val listExample = listOf(
    Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"), Item(id = 1, text = "요소"),
    Item(id = 2, text = "요소2"),
    Item(id = 3, text = "요소3"),
    Item(id = 4, text = "요소4"),
)
@Composable
fun TopBarExample(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(30.dp)
            .background(color = Color.Green),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "탑바"
        )
    }
}

@Composable
fun BottomBarExample(modifier: Modifier = Modifier) {

}

@Composable
fun FABExample(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .size(30.dp)
            .background(color = Color.Yellow),
        contentAlignment = Alignment.Center
    ){
        Text("FAB")
    }
}

@Composable
fun ScaffoldExample(modifier: Modifier = Modifier) {
    Scaffold(
        topBar = { TopBarExample() },
        bottomBar = { TopBarExample() },
        floatingActionButton = { FABExample() }
    ) {
        paddingValues ->
//        Column(
//            modifier = Modifier.padding(paddingValues)
//        ) {
//
//        }
        LazyColumnExample(
            modifier = modifier.padding(paddingValues),
            items = listExample
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ScaffoldExamplePreview() {
    ScaffoldExample()
}