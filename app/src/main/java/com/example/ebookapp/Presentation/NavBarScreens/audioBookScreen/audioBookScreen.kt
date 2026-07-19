package com.example.ebookapp.Presentation.NavBarScreens.audioBookScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ebookapp.R
import com.example.ebookapp.ui.theme.PrimaryColour

@Preview(showSystemUi = true)
@Composable
fun AudioBookScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(
//                top = 34.dp,
//                bottom = 34.dp
                    top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding(),
                    bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
                )
                .background(Color.White), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(Modifier.fillMaxWidth())
            {
                Spacer(modifier = Modifier.height(40.dp))
                AudioBookCarousel()
                Spacer(modifier = Modifier.height(8.dp))
//                NewAudioBook()
//                Spacer(modifier = Modifier.height(8.dp))
//                TrendingAudioBook()
//                Spacer(modifier = Modifier.height(8.dp))
//                ClassicAudioBook()
//                Spacer(modifier = Modifier.height(8.dp))
//                ThrillerAudioBook()
//                Spacer(modifier = Modifier.height(8.dp))
//                RomanceAudioBook()
//                Spacer(modifier = Modifier.height(8.dp))
//                EditorsChoiceAudioBook()
//                Spacer(modifier = Modifier.height(8.dp))
//                IslamicAudioBook()
//                Spacer(modifier = Modifier.height(8.dp))
//                HorrorAudioBook()
//                Spacer(modifier = Modifier.height(20.dp))


            }


        }
//        AudioBookTopBar(
//            categoryName = "Audio Book",
//            onBackClick = { /* TODO: Add navController.popBackStack() */ },
//        )

    }
}

@Composable
fun AudioBookCarousel() {
    Column(
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            modifier = Modifier.padding(start = 8.dp),
            text = "Today's Audiobook",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(4.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
                .padding(vertical = 4.dp, horizontal = 8.dp),
            colors = CardDefaults.cardColors(containerColor = PrimaryColour),
            elevation = CardDefaults.cardElevation(8.dp),
            shape = RoundedCornerShape(4.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(2.dp)
                    .background(Color.Transparent)
            ) {
                // Left Side
                Column(
                    modifier = Modifier
                        .weight(.3f)
                        .height(250.dp)
                        .background(Color.Transparent),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.SpaceAround
                ) {
                    Image(
                        painter = painterResource(R.drawable.t2),
                        contentDescription = "",
                        modifier = Modifier
                            .size(160.dp)
                            .padding(4.dp)
                            .align(Alignment.CenterHorizontally)
                            .shadow(.1.dp, shape = RoundedCornerShape(4.dp)),
                    )

                }
                // Right Side
                Column(
                    modifier = Modifier
                        .weight(.7f)
                        .fillMaxHeight()
                        .background(Color.Transparent),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp),

                        ) {
                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = "Atomic Habits",
                            fontSize = 22.sp,
                            color = Color.Yellow,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            modifier = Modifier.padding(2.dp),
                            text = "James Clear",
                            fontSize = 16.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 2.dp, end = 2.dp),
                            text = "Atomic Habits by James Clear is a powerful and practical guide to building better habits, breaking bad ones, and mastering",
                            fontSize = 12.sp,
                            color = Color.White,
                            maxLines = 3,
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .clickable { /* TODO: Handle Read Now */ },
                                shape = RoundedCornerShape(8.dp),
                                elevation = CardDefaults.cardElevation(4.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(
                                        0xFF00B8D4
                                    )
                                )

                            ) {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "Buy Now",
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        textAlign = TextAlign.Center,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(24.dp))

                            Text(
                                text = "250 ৳",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )


                        }
                    }
                }
            }


        }


    }
}
