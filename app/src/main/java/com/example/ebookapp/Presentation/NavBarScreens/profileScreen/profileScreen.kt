package com.example.ebookapp.Presentation.NavBarScreens.profileScreen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ebookapp.R
import com.example.ebookapp.ui.theme.PrimaryColour


@Composable
fun ProfileScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //TopBar
            TopBarProfileScreen(navController = navController)
            Spacer(modifier = Modifier.height(12.dp))
            //image section
            ImageNameSection(navController = navController)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Accounts Information",
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            AccountRelatedInfoSection(navController = navController)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Legal Information",
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            LegalInfoSection(navController = navController)
            Spacer(modifier = Modifier.height(16.dp))
            LogOutButton()
            Spacer(modifier = Modifier.height(16.dp))


        }

    }

}

@Composable
fun InfoItem(title: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(Color(0xDCEBF1F1))
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .height(40.dp)
                .padding(2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                fontSize = 18.sp,
                color = Color.Black,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(start = 16.dp)
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Next",
                tint = Color.Black,
                modifier = Modifier.padding(end = 16.dp)
            )
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
fun LegalInfoSection(navController: NavController) {
    val legalItems = listOf(
        "About Us" to { navController.navigate("aboutScreen") },
        "Help & Support" to { /* handle click */ },
        "Contact Us" to { /* handle click */ },
        "Terms & Conditions" to { /* handle click */ },
        "Subscription Terms & Conditions" to { /* handle click */ },
        "Refund Policy" to { /* handle click */ },
        "Licence" to { /* handle click */ },
        "Rating & Review Policy" to { /* handle click */ },
        "Version Details" to { /* handle click */ }
    )

    legalItems.forEach { (title, action) ->
        InfoItem(title = title, onClick = action)
    }
}


@Composable
fun AccountRelatedInfoSection(navController: NavController) {
    val accountsItem = listOf(
        "Orders" to { /* handle click */ },
        "Wishlist" to { /* handle click */ },
        "Payment Methods" to { /* handle click */ },
        "Notifications" to { /* handle click */ },
        "Subscription" to { /* handle click */ },
    )
    accountsItem.forEach { (title, action) ->
        InfoItem(title = title, onClick = action)
    }
}

@Composable
fun ImageNameSection(navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(Color(0xDCEBF1F1)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .background(
                    Color(0xDCEBF1F1),
                    shape = RoundedCornerShape(2.dp)
                ),// add some inner padding if you like
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.person),
                contentDescription = "profile image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .border(
                        width = 2.dp,
                        color = PrimaryColour,
                        shape = CircleShape
                    )
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Aminul Islam Munna",
                fontSize = 24.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            EditProfileButton(navController = navController)

        }
    }
}

@Composable
fun EditProfileButton(navController: NavController) {
    LocalContext.current

    Button(
        onClick = {
            navController.navigate("editProfileScreen")
        },

        modifier = Modifier
            .wrapContentSize()
            .padding(horizontal = 80.dp, vertical = 0.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black
        ),

        ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Edit Profile",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White,
            )
        }
    }
}

@Composable
fun TopBarProfileScreen(navController: NavController) {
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
                .clickable(onClick = { navController.popBackStack() }), tint = Color.White
        )
        Text(
            text = "Profile",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun LogOutButton() {
    val context = LocalContext.current
    Button(
        onClick = { Toast.makeText(context, "Log Out Clicked", Toast.LENGTH_SHORT).show() },
        modifier = Modifier
            .height(40.dp)
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = PrimaryColour
        ),
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Log Out",
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White,
            )
        }
    }
}
