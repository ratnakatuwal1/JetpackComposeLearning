package com.ratna.katuwal.jetpackcomposelearning

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column

import com.ratna.katuwal.jetpackcomposelearning.ui.theme.JetpackComposeLearningTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()

        setContent {
            JetpackComposeLearningTheme {

                    CounterScreen()

//                    ProfileCard("Sanju", 25, Color.GREEN)
//                    ProfileCard("Sanju", 25, Color.GREEN)
//                    ProfileCard("Sanju", 25, Color.GREEN)
//                    ProfileCard("Sanju", 25, Color.GREEN)
            }
        }
    }
}