package com.example.ebookapp.Presentation.NavBarScreens.libraryScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ebookapp.ui.theme.PrimaryColour


@Composable
fun LibraryScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(0) }

    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color.White)) {

        // Content behind the TopAppBar
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(top = 60.dp), // Prevent overlap with TopBar
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BookTabRow(
                selectedTabIndex = selectedTab,
                onTabSelected = { selectedTab = it }
            )

            when (selectedTab) {
                0 -> AllBookContent()
                1 -> EbookContent()
                2 -> AudioBookContent()
            }
        }

        // TopBar overlaid
        TopBarLibraryScreen(
            navController = navController,
            onFilterClick = { /* TODO: Handle filter */ },
            onRefreshClick = { /* TODO: Handle refresh */ },
            onBookSettingsClick = { /* TODO: Handle book settings */ },
            onMenuRefreshClick = { /* TODO: Handle menu refresh */ }
        )
    }
}


@Composable
fun BookTabRow(
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit
) {
    val tabs = listOf("All Book", "E-Book", "Audio Book")
    TabRow(
        selectedTabIndex = selectedTabIndex,
        containerColor = Color.White,
        contentColor = Color.Black,
        indicator = { tabPositions ->
            TabRowDefaults.SecondaryIndicator(
                Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),

                color = PrimaryColour // Make sure you define this somewhere (MaterialTheme.colorScheme.primary or your custom color)
            )
        }
    ) {
        tabs.forEachIndexed { index, title ->
            Tab(
                selected = selectedTabIndex == index,
                onClick = { onTabSelected(index) },
                text = {
                    Text(
                        title,
                        color = if (selectedTabIndex == index) PrimaryColour else Color.Black
                    )
                }
            )
        }
    }
}

@Composable
fun AllBookContent() {
    Text("Showing All Books", modifier = Modifier.padding(16.dp), color = Color.Black)
}

@Composable
fun EbookContent() {
    Text("Showing E-books", modifier = Modifier.padding(16.dp), color = Color.Black)
}

@Composable
fun AudioBookContent() {
    Text("Showing Audiobooks", modifier = Modifier.padding(16.dp), color = Color.Black)
}

@Composable
fun TopBarLibraryScreen(
    navController: NavController,
    onFilterClick: () -> Unit,
    onRefreshClick: () -> Unit,
    onBookSettingsClick: () -> Unit,
    onMenuRefreshClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(PrimaryColour)
    ) {
        // Back Icon
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back",
            tint = Color.White,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 16.dp)
                .size(28.dp)
                .clickable(onClick = { navController.popBackStack() })
        )

        // Title
        Text(
            text = "My Library",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )

        // Actions
        Row(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 8.dp)
        ) {
            IconButton(onClick = onFilterClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.List,
                    contentDescription = "Filter",
                    tint = Color.White
                )
            }
            IconButton(onClick = onRefreshClick) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Refresh",
                    tint = Color.White
                )
            }
            Box {
                IconButton(onClick = { expanded = true }) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Menu",
                        tint = Color.White
                    )
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Book Settings") },
                        onClick = {
                            expanded = false
                            onBookSettingsClick()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Refresh") },
                        onClick = {
                            expanded = false
                            onMenuRefreshClick()
                        }
                    )
                }
            }
        }
    }
}
