package com.ratna.katuwal.jetpackcomposelearning

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun CounterExample(modifier: Modifier = Modifier) {
    var count by rememberSaveable() {
        mutableStateOf(0)
    }

    Column() {
        Text("$count")
        count++
        Button(onClick = {}) {
            Text("Increment")
        }
    }
}