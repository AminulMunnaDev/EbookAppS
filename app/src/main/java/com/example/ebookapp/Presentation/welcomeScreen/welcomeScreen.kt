package com.example.ebookapp.Presentation.welcomeScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ebookapp.R
import com.example.ebookapp.ui.theme.PrimaryColour


@Composable
@Preview(showSystemUi = true)
fun WelcomeScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {


        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)

        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_ebook),
                contentDescription = "book Sticker",
                modifier = Modifier.size(100.dp)
            )
            Text(
                text = "Welcome to E-Book App!",
                fontSize = 30.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.size(10.dp))
            Row {
                Text(
                    text = "Read our",
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.size(5.dp))

                Text(
                    text = "Privacy Policy.",
                    color = PrimaryColour
                )
                Text(
                    text = "'Tap to Agree and Continue'",
                    color = Color.Gray
                )
            }
            Row {
                Text(
                    text = "Accept the",
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.size(5.dp))

                Text(
                    text = "Terms of Service.",
                    color = PrimaryColour
                )
            }
            Spacer(modifier = Modifier.size(25.dp))
            Button(
                onClick = {},
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.size(280.dp, 43.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryColour
                )
            ) {
                Text(text = "Agree and Continue", fontSize = 16.sp, color = Color.White)
            }

        }
        Column(
            modifier = Modifier.align(Alignment.BottomCenter),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "From",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black,
            )
            Row(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Spacer(modifier = Modifier.padding(horizontal = 1.dp))
                Text(
                    text = "E-Book App",
                    fontWeight = FontWeight.Bold,
                    color = PrimaryColour,
                    fontSize = 23.sp
                )


            }
        }

    }
}