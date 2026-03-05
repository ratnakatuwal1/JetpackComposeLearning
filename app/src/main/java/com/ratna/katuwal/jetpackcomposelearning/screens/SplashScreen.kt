package com.ratna.katuwal.jetpackcomposelearning.screens

import android.window.SplashScreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ratna.katuwal.jetpackcomposelearning.ColumnExample
import com.ratna.katuwal.jetpackcomposelearning.R

@Composable
fun SplashScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.fillMaxSize().background(colorResource(R.color.white)), Arrangement.Center, Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.img),
            contentDescription = null,
            modifier.size(180.dp, 180.dp)
        )
    }
}

@Composable
@Preview(showSystemUi = true)
fun SplashScreenPreview(modifier: Modifier = Modifier) {
    SplashScreen()
}