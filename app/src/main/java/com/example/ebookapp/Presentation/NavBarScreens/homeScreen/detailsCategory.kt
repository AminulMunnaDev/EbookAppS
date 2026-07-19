package com.example.ebookapp.Presentation.NavBarScreens.homeScreen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

import com.example.ebookapp.ui.theme.PrimaryColour
import java.io.File
import java.net.URLEncoder


@Composable
fun PdfBookRow(
    navController: NavController,
    pdfBook: List<PdfBookDataClass>,
    onClick: (PdfBookDataClass) -> Unit,
) {

    val context = LocalContext.current


    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
        ) {
            items(pdfBook) { pdfBook ->
                val encodedTitle = URLEncoder.encode(pdfBook.title, "UTF-8")
                val encodedAuthor = URLEncoder.encode(pdfBook.author, "UTF-8")
                val fileName = File(pdfBook.filepath).name
                val thumbnailResId = pdfBook.thumbnailResId
                val price = pdfBook.price ?: 0
                val discountPercent = pdfBook.discountPercent ?: 0
                val readLabel = pdfBook.readLabel ?: 0
                PdfBookItem(pdfBook = pdfBook, onClick = {
                    Toast.makeText(context, "${pdfBook.title} Clicked", Toast.LENGTH_SHORT)
                        .show() // Toast Clicked")

                    onClick(pdfBook)
                    navController.navigate("detailsScreen/$encodedTitle/$fileName/$thumbnailResId/$encodedAuthor/$price/$discountPercent/$readLabel")
                })
            }
        }

    }
}

@Composable
fun PdfBookItem(pdfBook: PdfBookDataClass, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(240.dp)
            .padding(8.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        )
        {
            Box(
                modifier = Modifier
                    .height(140.dp)
                    .fillMaxWidth(), contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = pdfBook.thumbnailResId),
                    contentDescription = pdfBook.title,
                    modifier = Modifier
                        .fillMaxHeight()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(8.dp)),

                    )
                // 🔴 Add Discount Badge (Top-Left Corner)
                pdfBook.discountPercent?.let { discount ->
                    val badgeColor = when (discount) {
                        in 1..30 -> PrimaryColour
                        in 31..75 -> Color.Red
                        else -> Color.Black
                    }

                    Text(
                        text = "$discount% OFF",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .background(badgeColor, shape = RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                // 🔴 Add ReadLabel Badge (bottom-right Corner)

                // Read Label (Bottom-Right)
                pdfBook.readLabel?.let { labelResId ->
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(6.dp)
                            .background(Color.White.copy(alpha = 0.7f), shape = CircleShape)
                            .padding(4.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = labelResId),
                            contentDescription = "Read Label",
                            tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

            }
            Spacer(modifier = Modifier.height(6.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = pdfBook.title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    fontSize = 14.sp,
                    color = Color.Black,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = pdfBook.author,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    fontSize = 12.sp,
                    color = Color.Black,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${pdfBook.price} ৳",
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    color = PrimaryColour,
                    fontSize = 14.sp,
                    overflow = TextOverflow.Ellipsis
                )

            }
        }
    }
}


data class PdfBookDataClass(
    val title: String,
    val filepath: String,
    val thumbnailResId: Int,
    val author: String,
    val price: Int?,
    val discountPercent: Int?,
    val readLabel: Int?
)