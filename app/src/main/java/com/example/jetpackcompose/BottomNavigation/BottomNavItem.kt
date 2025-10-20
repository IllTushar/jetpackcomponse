package com.example.jetpackcompose.BottomNavigation

import com.example.jetpackcompose.R


sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: Int
) {

    object Home : BottomNavItem("home", "Home", R.drawable.outline_add_home_work_24)
    object WishList : BottomNavItem("wishlist", "WishList", R.drawable.heart)
    object Setting : BottomNavItem("setting", "Setting", R.drawable.settings)
}