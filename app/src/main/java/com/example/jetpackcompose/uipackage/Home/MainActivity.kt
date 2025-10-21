package com.example.jetpackcompose.uipackage.Home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels


import com.example.jetpackcompose.BottomNavigation.MainScreen
import com.example.jetpackcompose.uipackage.Home.viewmodel.product_view_model

import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val productViewModel: product_view_model by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MainScreen(productViewModel)
        }
    }
}

