package com.example.ebookapp.Presentation.NavBarScreens.ebookScreen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ebookapp.Presentation.NavBarScreens.homeScreen.PdfBookDataClass
import com.example.ebookapp.Presentation.NavBarScreens.homeScreen.PdfBookItem
import com.example.ebookapp.R
import com.example.ebookapp.ui.theme.PrimaryColour

@Preview(showSystemUi = true)
@Composable
fun EbookScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        TopBarEbookScreen(navController = NavController(LocalContext.current))
        MyVerticalGrid()
    }

}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MyVerticalGrid() {
    val pdfList = listOf(
        PdfBookDataClass(
            "Horror Nights",
            "file:///storage/emulated/0/Books/horror.pdf",
            R.drawable.t5,
            "Islam",
            200,
            45,
            R.drawable.ic_headphone
        ), PdfBookDataClass(

            "Love Stories",
            "file:///storage/emulated/0/Books/love.pdf",
            R.drawable.t2,
            "Aisha Khan",
            150,
            30,
            null
        ), PdfBookDataClass(

            "TB - Biology",
            "file:///storage/emulated/0/Books/biology.pdf",
            R.drawable.t3,
            "Dr. Rahman",
            320,
            30,
            R.drawable.ic_bookiconn

        ), PdfBookDataClass(

            "Science Guide",
            "file:///storage/emulated/0/Books/science.pdf",
            R.drawable.t4,
            "Professor Alam",
            280,
            30,
            R.drawable.ic_headphone

        ), PdfBookDataClass(

            "Mystery Tales",
            "file:///storage/emulated/0/Books/mystery.pdf",
            R.drawable.t5,
            "Nadia Chowdhury",
            175,
            30,
            R.drawable.ic_headphone

        ), PdfBookDataClass(

            "Romantic Poems",
            "file:///storage/emulated/0/Books/poems.pdf",
            R.drawable.t6,
            "Fahim Ahmed",
            100,
            null,
            R.drawable.ic_headphone

        ), PdfBookDataClass(

            "Fantasy World",
            "file:///storage/emulated/0/Books/fantasy.pdf",
            R.drawable.t7,
            "Sarah Islam",
            210,
            30,
            null

        ), PdfBookDataClass(

            "Programming Kotlin",
            "file:///storage/emulated/0/Books/kotlin.pdf",
            R.drawable.t8,
            "Tanvir Hossain",
            400,
            30,
            R.drawable.ic_headphone

        ), PdfBookDataClass(

            "Android Development",
            "file:///storage/emulated/0/Books/android.pdf",
            R.drawable.t9,
            "Mahmudul Hasan",
            350,
            30,
            R.drawable.ic_headphone

        ), PdfBookDataClass(

            "Cookbook Recipes",
            "file:///storage/emulated/0/Books/cooking.pdf",
            R.drawable.t10,
            "Raihan Kabir",
            120,
            30,
            R.drawable.ic_headphone

        )
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2), // 2 columns
        modifier = Modifier
            .background(Color.White)
            .fillMaxSize()
            .padding(top = 2.dp, bottom = 2.dp, start = 2.dp, end = 2.dp),
        contentPadding = PaddingValues(4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(pdfList) { pdfBook ->
            PdfBookItem(pdfBook = pdfBook, onClick = {

            })
        }
    }
}

@Composable
fun TopBarEbookScreen(navController: NavController) {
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
                .clickable(onClick = { navController.popBackStack() }),
            tint = Color.White
        )
        Text(
            text = "E-Books",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}
