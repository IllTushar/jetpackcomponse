package com.example.jetpackcompose.BottomNavigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.jetpackcompose.uipackage.Home.screen.ProductList

import com.example.jetpackcompose.uipackage.Home.viewmodel.product_view_model


@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier,
    productViewModel: product_view_model
) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") { HomeScreen(productViewModel) }
        composable("wishlist") { WishListScreen() } // ✅ add this
        composable("setting") { SettingScreen() }
    }
}

@Composable
fun SettingScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Setting Screen", style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun WishListScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "WishList Screen", style = MaterialTheme.typography.headlineMedium)
    }
}


@Composable
fun HomeScreen(productViewModel: product_view_model) {
    ProductList(productViewModel)
}


