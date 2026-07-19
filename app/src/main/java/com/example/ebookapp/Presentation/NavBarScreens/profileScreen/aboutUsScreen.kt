package com.example.ebookapp.Presentation.NavBarScreens.profileScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ebookapp.ui.theme.PrimaryColour

@Composable
fun AboutUsScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    )
    {
        AboutUsTopBar(navController = navController)
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Welcome to E-Book App!",
            color = Color.Black,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Welcome to BookNest, your trusted destination for eBooks and audiobooks that ignite imagination, fuel learning, and bring stories to life. We are passionate about making reading and listening easy, enjoyable, and affordable for everyone. With a wide range of titles across genres, curated recommendations, and a user-friendly experience, BookNest helps you discover, read, and listen anytime, anywhere. Whether you’re curled up with an eBook or on the go with an audiobook, we’re here to support your journey. Join our growing community of book lovers and let’s explore the world of stories together!",
            color = Color.Black,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 24.dp, bottom = 8.dp),
            textAlign = TextAlign.Justify
        )
    }


}

@Composable
fun AboutUsTopBar(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(PrimaryColour)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back",
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 16.dp)
                .size(28.dp)
                .clickable { navController.popBackStack() },
            tint = Color.White
        )
        Text(
            text = "About Us",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}