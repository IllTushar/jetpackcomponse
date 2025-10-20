package com.example.jetpackcompose.uipackage.Home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.jetpackcompose.BottomNavigation.MainScreen
import com.example.jetpackcompose.uipackage.Home.screen.productList
import com.example.jetpackcompose.uipackage.Home.viewmodel.product_view_model
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MainScreen()
        }
    }
}

