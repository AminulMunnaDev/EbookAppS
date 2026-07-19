package com.example.ebookapp.Presentation.NavBarScreens.homeScreen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ebookapp.R
import com.example.ebookapp.ui.theme.TopBarColour


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
) {
    val pdfList = listOf(
        PdfBookDataClass(
            "Horror Nights",
            "agunerporoshmoni.pdf",
            R.drawable.t5,
            "Islam",
            200,
            45,
            R.drawable.ic_headphone
        ),
        PdfBookDataClass(

            "Love Stories",
            "deybb.pdf",
            R.drawable.t2,
            "Aisha Khan",
            150,
            30,
            null
        ),
        PdfBookDataClass(

            "TB - Biology",
            "banglabook.pdf",
            R.drawable.t3,
            "Dr. Rahman",
            320,
            30,
            R.drawable.ic_bookiconn

        ),
        PdfBookDataClass(

            "Science Guide",
            "bshahitto.pdf",
            R.drawable.t4,
            "Professor Alam",
            280,
            30,
            R.drawable.ic_headphone

        ),
        PdfBookDataClass(

            "Mystery Tales",
            "deybb.pdf",
            R.drawable.t5,
            "Nadia Chowdhury",
            175,
            30,
            R.drawable.ic_headphone

        ),
        PdfBookDataClass(

            "Romantic Poems",
            "bshahitto",
            R.drawable.t6,
            "Fahim Ahmed",
            100,
            null,
            R.drawable.ic_headphone

        ),
        PdfBookDataClass(

            "Fantasy World",
            "fera.pdf",
            R.drawable.t7,
            "Sarah Islam",
            210,
            30,
            null

        ),
        PdfBookDataClass(

            "Programming Kotlin",
            "ict.pdf",
            R.drawable.t8,
            "Tanvir Hossain",
            400,
            30,
            R.drawable.ic_headphone

        ),
        PdfBookDataClass(

            "Android Development",
            "jonomjonom.pdf",
            R.drawable.t9,
            "Mahmudul Hasan",
            350,
            30,
            R.drawable.ic_headphone

        ),
        PdfBookDataClass(

            "Cookbook Recipes",
            "math.pdf",
            R.drawable.t10,
            "Raihan Kabir",
            120,
            30,
            R.drawable.ic_headphone

        )
    )

//motherColumn
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween

    ) {
        //BACKGROUNDColumn
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(
                    RoundedCornerShape(
                        bottomStart = 35.dp,
                        bottomEnd = 35.dp
                    )
                )
                .background(Color.LightGray), verticalArrangement = Arrangement.SpaceAround
        )
        {
            //searchbarCarouselColumn
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
            )
            {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(TopBarColour)
                ) {
                    Spacer(modifier = Modifier.padding(top = 24.dp))
                    SearchBarWithCartRow()
                    Spacer(modifier = Modifier.padding(top = 4.dp))
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(165.dp)
                        .background(Color.White)
                ) {
                    CarouselSection()

                }


            }

        }
        //BodyColumn
        Column(
            modifier = Modifier
                .fillMaxWidth()
        )
        {
            Column(modifier = Modifier.fillMaxWidth()) {
                CategoryRow(
                    categories = listOf(
                        "All",
                        "New",
                        "Horror",
                        "Love",
                        "Textbook",
                        "Electronics",
                        "New",
                        "Horror",
                        "Love",
                        "Textbook",
                        "Electronics"
                    ),

                    ) { selectedCategory ->
                    Log.d("CategorySelected", "Selected: $selectedCategory")
                }
                //       PDF Book Row Section
                PdfBookRow(navController = navController, pdfBook = pdfList) { selectedBook ->
                    Log.d("BookSelected", "Selected: $selectedBook")
                }

            }

        }

    }
}

@Preview(showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(navController = NavController(LocalContext.current))
}
