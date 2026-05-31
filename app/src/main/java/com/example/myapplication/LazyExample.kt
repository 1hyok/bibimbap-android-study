package com.example.myapplication

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Item(val id: Long, val text: String)

@Composable
fun ColumnExample(modifier: Modifier = Modifier) {
    Column {
        Text(text = "정일혁")
        Text(text = "정일혁")
        Text(text = "정일혁")
        Text(text = "정일혁")
    }
    val item = Item(id = 1, text = "정일혁")
    val item2 = Item(id = 1, text = "정일혁")

}

@Composable
fun LazyColumnExample(
    modifier: Modifier = Modifier,
    items: List<Item>
) {
    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        item {
            Text(text = "item 블록")
            Spacer(modifier = Modifier.height(50.dp))
        }

        items(items) { item ->
            Text(text = item.text)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ColumnExamplePreview() {
    ColumnExample()
}

@Preview(showBackground = true)
@Composable
private fun LazyExamplePreview() {
    LazyColumnExample(
        items = listOf(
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
    )
}