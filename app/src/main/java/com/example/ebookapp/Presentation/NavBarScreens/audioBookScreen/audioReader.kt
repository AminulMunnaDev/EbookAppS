package com.example.ebookapp.Presentation.NavBarScreens.audioBookScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ebookapp.Presentation.NavBarScreens.ebookScreen.BookCommentsAndReviews
import com.example.ebookapp.Presentation.NavBarScreens.ebookScreen.BookSpecificationContent
import com.example.ebookapp.Presentation.NavBarScreens.ebookScreen.ExpandableBookDescription
import com.example.ebookapp.R
import com.example.ebookapp.ui.theme.PrimaryColour


@Composable
fun AudioReader(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        AudioReaderTopBar(navController = navController)
        AudioReaderBody()
        AudioBookPageCountCategorySection()
        ListenBuySectionButton(navController = navController)
        AudioBookDetailsTabSection(description = "Atomic Habits by James Clear is a comprehensive, practical guide on how to change your habits and get 1% better every day. Using a framework called the Four Laws of Behavior Change, Atomic Habits teaches readers a simple set of rules for creating good habits and breaking bad ones.")
    }
}

@Composable
fun AudioReaderBody() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .padding(8.dp)
            .background(Color.White)
    ) {
        // Left Side
        Column(
            modifier = Modifier
                .weight(.4f)
                .height(250.dp)
                .background(Color.White),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(14.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                shape = RoundedCornerShape(4.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.t2),
                    contentDescription = "",
                    modifier = Modifier
                        .size(180.dp)
                        .padding(4.dp)
                )
            }

        }


        // Right Side
        Column(
            modifier = Modifier
                .weight(.6f)
                .fillMaxHeight()
                .background(Color.White),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = 24.dp, start = 16.dp, bottom = 8.dp, end = 8.dp
                    ),

                ) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "Atomic Habits",
                    fontSize = 24.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = 8.dp, bottom = 8.dp, end = 8.dp
                        ), verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.Create,
                        contentDescription = "writer Icon",
                        modifier = Modifier.size(18.dp),
                        tint = Color(0xFF00B8D4)
                    )

                    Text(
                        modifier = Modifier.padding(start = 8.dp),
                        text = "James clear",
                        fontSize = 18.sp,
                        color = PrimaryColour
                    )
                }

                Card(
                    modifier = Modifier
                        .wrapContentSize(align = Alignment.Center)
                        .background(Color.White)
                        .padding(8.dp),
                    elevation = CardDefaults.cardElevation(8.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA)),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Surface(
                        modifier = Modifier.padding(4.dp),
                        shape = RoundedCornerShape(4.dp),
                        color = Color(0xFFFAFAFA),

                        ) {

                        Text(
                            text = "self-motivation",
                            fontSize = 12.sp,
                            color = Color.Black,
                            modifier = Modifier.padding(8.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start

                ) {
                    Text(
                        modifier = Modifier.wrapContentSize(),
                        text = "450৳",
                        color = PrimaryColour,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        modifier = Modifier.wrapContentSize(), text = "700৳", style = TextStyle(
                            textDecoration = TextDecoration.LineThrough,
                        ), color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(24.dp))
                    Icon(
                        painter = painterResource(R.drawable.ic_add_cart),
                        contentDescription = "",
                        modifier = Modifier.size(32.dp),
                        tint = Color.Black
                    )
                }
            }
        }
    }
}

@Composable
fun AudioReaderTopBar(navController: NavController) {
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
                .clickable {
                    navController.popBackStack()
                },
            tint = Color.White
        )
        Text(
            text = "Audio Book",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun ListenBuySectionButton(navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth(1f)
            .height(50.dp)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Card(
            modifier = Modifier
                .weight(.5f)
                .height(50.dp)
                .clickable { navController.navigate("audio_details/a1.mp3") },
            shape = RoundedCornerShape(8.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Listen Now",
                    color = PrimaryColour,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
        Spacer(Modifier.width(8.dp))
        Card(
            modifier = Modifier
                .weight(.5f)
                .height(50.dp)
                .clickable { /* TODO: Handle Buy Now */ },
            shape = RoundedCornerShape(8.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF00B8D4))
        ) {
            Box(
                modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Buy Now",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }

}

@Composable
fun AudioBookDetailsTabSection(description: String) {
    var selectedTab by remember { mutableStateOf(0) }

    val tabs = listOf("Summary", "Specification", "Comments & Reviews")

    Column {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            contentColor = Color.Black,
            indicator = { tabPositions ->
                TabRowDefaults.Indicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTab]), color = PrimaryColour
                )
            }) {
            tabs.forEachIndexed { index, title ->
                Tab(selected = selectedTab == index, onClick = { selectedTab = index }, text = {
                    Text(
                        title, color = if (selectedTab == index) PrimaryColour else Color.Black
                    )
                })
            }
        }

        when (selectedTab) {
            0 -> ExpandableBookDescription(description)
            1 -> BookSpecificationContent()
            2 -> BookCommentsAndReviews()
        }
    }
}

@Composable
fun AudioBookPageCountCategorySection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,// total height for the row
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(horizontal = 6.dp)
                .background(Color.White),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "5.0", fontSize = 12.sp, color = Color.Black
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    painter = painterResource(R.drawable.ic_star),
                    contentDescription = "star icon",
                    modifier = Modifier.size(18.dp),
                    tint = Color.Black
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Reviews", fontSize = 12.sp, color = Color.Black
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    fontSize = 12.sp, text = "(12)", color = Color.Black
                )
            }
        }
        VerticalDivider(
            thickness = .5.dp, color = Color.Black, modifier = Modifier.padding(vertical = 16.dp)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(horizontal = 10.dp)
                .background(Color.White),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_audiobook),
                    contentDescription = "book icon",
                    modifier = Modifier.size(24.dp),
                    tint = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "eBook", color = Color.Black, fontSize = 12.sp
                )
            }
        }
        VerticalDivider(
            thickness = .5.dp, color = Color.Black, modifier = Modifier.padding(vertical = 16.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(horizontal = 10.dp)
                .background(Color.White),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_bookmark),
                    contentDescription = "book icon",
                    modifier = Modifier.size(24.dp),
                    tint = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Wishlist", color = Color.Black, fontSize = 12.sp
                )
            }
        }
        VerticalDivider(
            thickness = .5.dp, color = Color.Black, modifier = Modifier.padding(vertical = 16.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(horizontal = 10.dp)
                .background(Color.White),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "3", color = Color.Black, fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Chapters", color = Color.Black, fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun AudioReaderPreview() {
    AudioReader(navController = NavController(LocalContext.current))
}


