package com.example.ebookapp.Presentation.splashScreen


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ebookapp.R
import kotlinx.coroutines.delay


@Composable
fun SplashScreen(onTimeOut: () -> Unit) {
    // Display a simple logo or animation here
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Add any logo or custom content you want
        Image(
            painter = painterResource(id = R.drawable.person),
            contentDescription = "Logo",
            modifier = Modifier.size(200.dp),
            alignment = Alignment.Center,
        )
    }

    // Use LaunchedEffect to delay navigation after a certain time
    LaunchedEffect(Unit) {
        delay(3000) // Splash screen will be shown for 3 seconds
        onTimeOut()
    }
}