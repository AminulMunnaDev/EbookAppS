package com.example.ebookapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ebookapp.Presentation.MainScreen
import com.example.ebookapp.ui.theme.EBookAppTheme


class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EBookAppTheme {
//                AppNavigation()
//                EbookScreen()
                MainScreen()
//                AudioBookScreen()
//             SingleDetailsScreen()
            }
        }
    }
}

