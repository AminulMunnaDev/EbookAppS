package com.example.ebookapp.Presentation.NavBarScreens.ebookScreen

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.ebookapp.Presentation.NavBarScreens.homeScreen.PdfBookDataClass
import com.example.ebookapp.Presentation.viewModels.SingleScreenViewModel
import com.example.ebookapp.R
import com.example.ebookapp.ui.theme.PrimaryColour
import java.net.URLEncoder

@Composable
fun EbookDetailsScreen(
    navController: NavController,
    title: String,
    filepath: String,  // This is the reconstructed full path
    thumbnailResId: Int,
    author: String,
    price: Int,
    discountPercent: Int,
    readLabel: Int,
    viewModel: SingleScreenViewModel = viewModel(),
) {
    //Observe data
    val pdfBookDetails by viewModel.pdfBookDetails.observeAsState()
    //set data from Viewmodel
    LaunchedEffect(title, filepath, thumbnailResId, author, price, discountPercent, readLabel) {
        viewModel.setPdfBookDetails(
            title,
            filepath,
            thumbnailResId,
            author,
            price,
            discountPercent,
            readLabel
        )
    }

    // If pdfBookDetails is null, show a loading indicator
    if (pdfBookDetails == null) {
        CircularProgressIndicator(modifier = Modifier.fillMaxWidth())
    } else {
        pdfBookDetails?.let { pdfBook ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())

                ) {
                    TopBarEbookDetails(navController = navController)
                    // Content goes here
                    ContentSection(pdfBook = pdfBook)
//                    pageCount Category Section
                    BookPageCountCategorySection()
                    //read book or buy book button
                    ReadBuySectionButton(navController = navController, filepath = pdfBook.filepath)
                    Spacer(modifier = Modifier.height(4.dp))
                    //description Section
                    BookDetailsTabSection(
                        description = "This is a long book description that can be expanded or collapsed to show more or less" +
                                "" + "details about the book.This is a long book description that can be expanded or collapsed to show more or" +
                                " less details about the book." +
                                "This is a long book description that can be expanded or collapsed to show more or less details about the book."
                    )

                }
            }

        }
    }

}

@Composable
fun ContentSection(pdfBook: PdfBookDataClass) {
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
                    painter = painterResource(id = pdfBook.thumbnailResId),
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
                        top = 24.dp,
                        start = 16.dp,
                        bottom = 8.dp,
                        end = 8.dp
                    ),

                )
            {
                Text(
                    modifier = Modifier
                        .fillMaxWidth(),
                    text = pdfBook.title,
                    fontSize = 24.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = 8.dp,
                            bottom = 8.dp,
                            end = 8.dp
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.Create,
                        contentDescription = "writer Icon",
                        modifier = Modifier.size(18.dp),
                        tint = Color(0xFF00B8D4)
                    )

                    Text(
                        modifier = Modifier.padding(start = 8.dp),
                        text = pdfBook.author,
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
                        modifier = Modifier
                            .padding(4.dp),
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
                        modifier = Modifier
                            .wrapContentSize(),
                        text = "${pdfBook.price}৳",
                        color = PrimaryColour,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        modifier = Modifier
                            .wrapContentSize(),
                        text = "${pdfBook.discountPercent}৳",
                        style = TextStyle(
                            textDecoration = TextDecoration.LineThrough,
                        ),
                        color = Color.Black,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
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
fun SubCategorySection(
    subCategories: List<String> = listOf(
        "Self-Motivation", "Productivity", "Mental Health", "Finance",
        "Leadership", "Creativity", "Mindfulness", "Relationships"
    )
) {
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, top = 8.dp, bottom = 8.dp)
    ) {
        // This should correctly use the list of subCategories.
        items(subCategories) { category ->
            val isSelected = selectedCategory == category

            Card(
                modifier = Modifier
                    .padding(end = 8.dp)
                    .wrapContentSize(align = Alignment.Center)
                    .background(Color.White)
                    .clickable { selectedCategory = category }, // 🔥 Clickable
                elevation = CardDefaults.cardElevation(6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) Color(0xFFB2C8DC).copy(alpha = 0.1f) else Color(
                        0xFFFAFAFA
                    )
                ),
                shape = RoundedCornerShape(4.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .padding(4.dp),

                    shape = RoundedCornerShape(4.dp),
                    color = if (isSelected) Color(0xFFBBDEFB) else Color(0xFFFAFAFA)
                ) {
                    Text(
                        text = category,
                        fontSize = 12.sp,
                        color = Color(0xFF0E0E0E),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
fun ReadBuySectionButton(
    navController: NavController,
    filepath: String

) {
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
                .clickable {
                    //encode filepath to make it safe for navigation
                    val encodedFilepath = URLEncoder.encode(filepath, "UTF-8")
                    navController.navigate("readPdf/$encodedFilepath")

                },
            shape = RoundedCornerShape(8.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Read Now",
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .clickable { /* TODO: Handle Buy Now */ },
            shape = RoundedCornerShape(8.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF00B8D4))
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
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
fun BookDetailsTabSection(description: String) {
    var selectedTab by remember { mutableStateOf(0) }

    val tabs = listOf("Summary", "Specification", "Comments & Reviews")

    Column {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            contentColor = Color.Black,
            indicator = { tabPositions ->
                TabRowDefaults.Indicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = PrimaryColour
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            title,
                            color = if (selectedTab == index) PrimaryColour else Color.Black
                        )
                    }
                )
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
fun SpecificationItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Color.Black, fontWeight = FontWeight.SemiBold)
        Text(value, color = Color.Black, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun BookSpecificationContent() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Specification Section",
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))


        SpecificationItem("author", "James Clear")
        SpecificationItem("Author :", "John Doe")
        SpecificationItem("Publisher :", "Publisher Name")
        SpecificationItem("Release date :", "10th May")
        SpecificationItem("Country :", "England")
        SpecificationItem("Language :", "English")

        // Add more specification details here
    }
}

@Composable
fun ExpandableBookDescription(
    description: String,
    minimizedMaxLines: Int = 2 // Show only 3 lines initially
) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .animateContentSize(
                tween(
                    durationMillis = 100,
                    easing = FastOutSlowInEasing
                )
            ),
    ) {
        Text(
            text = description,
            maxLines = if (expanded) Int.MAX_VALUE else minimizedMaxLines,
            overflow = TextOverflow.Ellipsis,
            fontSize = 14.sp,
            color = Color.DarkGray
        )
        Text(
            text = if (expanded) "Read Less" else "Read More",
            color = PrimaryColour,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            modifier = Modifier
                .padding(top = 2.dp)
                .clickable { expanded = !expanded }
        )
    }
}


@Composable
fun BookCommentsAndReviews() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Comments & Reviews Section", fontWeight = FontWeight.Bold, color = Color.Black)
        Text("No comments yet. Be the first to review!", color = Color.Black)
        // Later you can add LazyColumn for a list of comments
    }
}

@Composable
fun BookPageCountCategorySection() {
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
                    text = "5.0",
                    fontSize = 12.sp,
                    color = Color.Black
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
                    text = "Reviews",
                    fontSize = 12.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    fontSize = 12.sp,
                    text = "(12)",
                    color = Color.Black
                )
            }
        }
        VerticalDivider(
            thickness = .5.dp,
            color = Color.Black,
            modifier = Modifier.padding(vertical = 16.dp)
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
                modifier = Modifier
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_ebook),
                    contentDescription = "book icon",
                    modifier = Modifier.size(24.dp),
                    tint = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "eBook",
                    color = Color.Black,
                    fontSize = 12.sp
                )
            }
        }
        VerticalDivider(
            thickness = .5.dp,
            color = Color.Black,
            modifier = Modifier.padding(vertical = 16.dp)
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
                modifier = Modifier
                    .fillMaxWidth(),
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
                    text = "Wishlist",
                    color = Color.Black,
                    fontSize = 12.sp
                )
            }
        }
        VerticalDivider(
            thickness = .5.dp,
            color = Color.Black,
            modifier = Modifier.padding(vertical = 16.dp)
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
                modifier = Modifier
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "70",
                    color = Color.Black,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(5.dp))
//                HorizontalDivider(
//                    thickness = .5.dp,
//                    color = Color.Black,
//                    modifier = Modifier.padding(
//                        start = 24.dp,
//                        end = 24.dp,
//                        top = 4.dp,
//                        bottom = 4.dp
//                    )
//                )

                Text(
                    text = "Page",
                    color = Color.Black,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun TopBarEbookDetails(navController: NavController) {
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
                }, tint = Color.White
        )
        Text(
            text = "E-Book",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}