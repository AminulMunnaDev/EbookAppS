package com.example.ebookapp.Presentation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ebookapp.Presentation.NavBarScreens.audioBookScreen.AudioBookScreen
import com.example.ebookapp.Presentation.NavBarScreens.ebookScreen.EbookScreen
import com.example.ebookapp.Presentation.NavBarScreens.homeScreen.HomeScreen
import com.example.ebookapp.Presentation.NavBarScreens.libraryScreen.LibraryScreen
import com.example.ebookapp.Presentation.NavBarScreens.profileScreen.ProfileScreen
import com.example.ebookapp.Presentation.NavBarScreens.profileScreen.AboutUsScreen
import com.example.ebookapp.Presentation.NavBarScreens.profileScreen.EditProfileScreen
import com.example.ebookapp.Presentation.NavBarScreens.audioBookScreen.AudioBookDetailsScreen
import com.example.ebookapp.Presentation.NavBarScreens.audioBookScreen.AudioReader
import com.example.ebookapp.Presentation.NavBarScreens.ebookScreen.EbookDetailsScreen
import com.example.ebookapp.Presentation.NavBarScreens.ebookScreen.ReadPdfScreen
import com.example.ebookapp.Presentation.NavBarScreens.profileScreen.LoginForm
import com.example.ebookapp.Presentation.NavBarScreens.profileScreen.RegisterForm
import com.example.ebookapp.Presentation.splashScreen.SplashScreen
import com.example.ebookapp.R
import java.net.URLDecoder

data class NavItem(val label: String, val icon: Int)

@Composable
fun MainScreen() {
    val navController = rememberNavController() // Initialize NavController
    val navItemList = listOf(
        NavItem("Home", R.drawable.ic_home),
        NavItem("Audio book", R.drawable.ic_audiobook),
        NavItem("eBook", R.drawable.ic_ebook),
        NavItem("Library", R.drawable.ic_library),
        NavItem("Profile", R.drawable.ic_profile),
    )
    val bottomBarRoutes = navItemList.map { it.label }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    var selectedIndex by remember {
        mutableStateOf(0)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            AnimatedVisibility(
                visible = currentRoute in bottomBarRoutes,
                enter = slideInVertically { it } + fadeIn(),
                exit = slideOutVertically { it } + fadeOut()
            ) {
                if (currentRoute in bottomBarRoutes)
                    CustomBottomNavBar(
                        navItems = navItemList,
                        selectedIndex = selectedIndex,
                        onItemSelected = { index ->
                            if (selectedIndex != index) {
                                selectedIndex = index
                                navController.navigate(navItemList[index].label) {
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
            }

        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "Home",//"splash",
            Modifier.padding(innerPadding)
        ) {
            composable("splash") {
                SplashScreen(onTimeOut = {
                    navController.navigate("Home") {
                        popUpTo("splash") {
                            inclusive = true
                        }
                    }
                })
            }
            //Nav item
            composable("Home") {
                HomeScreen(
                    navController = navController
                )
            }
            composable("AudioBook") { AudioBookScreen() }
            //DUMMY AUDIO SCREEN
            composable("Audio book") { AudioReader(navController = navController) }

            composable("eBook") { EbookScreen() }
            composable("Library") { LibraryScreen(navController) }
            //ProfileNavIconForLogin
            composable("Profile") {
                LoginForm(navController) // dummy login
            }
            //ProfileNavIconForLogin
            composable("LoginToProfile") {
                ProfileScreen(navController)
            }
            composable("register") { RegisterForm(navController) }

            composable("login") { LoginForm(navController) }


            //Edit Profile
            composable("editProfileScreen") { EditProfileScreen(navController) }
            //About Us
            composable("aboutScreen") { AboutUsScreen(navController) }
            //Audio Book
//            composable("audioReader") {
//                AudioReader(navController = navController)
//            }
            composable("audio_details/{audioFile}") { backStackEntry ->
                val audioFile = backStackEntry.arguments?.getString("audioFile")
                AudioBookDetailsScreen(audioFile = audioFile ?: "", navController = navController)
            }

            //details Screen
            composable(
                "detailsScreen/{title}/{fileName}/{thumbnailResId}/{author}/{price}/{discountPercent}/{readLabel}",
                arguments = listOf(
                    navArgument("title") { type = NavType.StringType },
                    navArgument("fileName") { type = NavType.StringType },
                    navArgument("thumbnailResId") { type = NavType.IntType },
                    navArgument("author") { type = NavType.StringType },
                    navArgument("price") { type = NavType.IntType },
                    navArgument("discountPercent") { type = NavType.IntType },
                    navArgument("readLabel") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val title =
                    URLDecoder.decode(backStackEntry.arguments?.getString("title") ?: "", "UTF-8")
                val fileName = backStackEntry.arguments?.getString("fileName") ?: ""
                val thumbnailResId = backStackEntry.arguments?.getInt("thumbnailResId") ?: 0
                val author =
                    URLDecoder.decode(backStackEntry.arguments?.getString("author") ?: "", "UTF-8")
                val price = backStackEntry.arguments?.getInt("price") ?: 0
                val discountPercent = backStackEntry.arguments?.getInt("discountPercent") ?: 0
                val readLabel = backStackEntry.arguments?.getInt("readLabel") ?: 0

                val fullPath = fileName
                EbookDetailsScreen(
                    navController = navController,
                    title = title,
                    filepath = fullPath,
                    thumbnailResId = thumbnailResId,
                    author = author,
                    price = price,
                    discountPercent = discountPercent,
                    readLabel = readLabel
                )
            }
            //Pdf Reader
            composable(
                "readPdf/{filepath}",
                arguments = listOf(navArgument("filepath") { type = NavType.StringType })
            ) { backStackEntry ->
                val filepath =
                    URLDecoder.decode(
                        backStackEntry.arguments?.getString("filepath") ?: "",
                        "UTF-8"
                    )
                ReadPdfScreen(filepath = filepath, navController)
            }
        }

    }
}


@Composable
fun CustomNavBarItem(
    icon: Int,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val iconSize = if (selected) 22.dp else 20.dp
    val textSize = if (selected) 14.sp else 12.sp

    Column(
        modifier = Modifier
            .clickable(
                interactionSource = interactionSource,
                indication = null, // 🔥 No ripple!
                onClick = onClick
            )
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = label,
            modifier = Modifier.size(iconSize),
            tint = if (selected) Color(0xFFF6EEEE) else Color.White
        )
        Text(
            text = label,
            color = Color.White,
            fontSize = textSize
        )
    }
}

@Composable
fun CustomBottomNavBar(
    navItems: List<NavItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,

    ) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
            .background(Color(0xFF13253D))
            .padding(
                top = 0.dp,
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding(),
                start = 24.dp,
                end = 24.dp
            ),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        navItems.forEachIndexed { index, item ->
            CustomNavBarItem(
                icon = item.icon,
                label = item.label,
                selected = selectedIndex == index,
                onClick = { onItemSelected(index) }
            )
        }
    }
}



