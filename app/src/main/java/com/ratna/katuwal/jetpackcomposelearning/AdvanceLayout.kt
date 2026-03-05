package com.ratna.katuwal.jetpackcomposelearning

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun LazyColumnExample(modifier: Modifier = Modifier) {

    LazyColumn {
        items(100) { index ->
            Text("Item $index ", modifier = Modifier.padding(8.dp))
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun LazyColumnPreview(modifier: Modifier = Modifier) {
    LazyColumnExample()
}