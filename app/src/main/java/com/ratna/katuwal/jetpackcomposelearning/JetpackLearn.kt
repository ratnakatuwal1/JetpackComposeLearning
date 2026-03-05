package com.ratna.katuwal.jetpackcomposelearning


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

//@Composable
//fun Greet(name: String) {
//    Text("Hello $name")
//}

//fun ProfileCard (name: String, age: Int, color: Int){
//    Text("$name $age $color")
//}

@Composable
fun CounterScreen() {

    var count by remember { mutableStateOf(0) }
    Column {
        Text("$count", modifier = Modifier.padding(16.dp))
        Button(onClick = {
            count++

        }) {
            Text("Increment")
        }
    }

}