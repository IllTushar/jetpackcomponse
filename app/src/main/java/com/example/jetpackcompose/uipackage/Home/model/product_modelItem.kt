package com.example.jetpackcompose.uipackage.Home.model

data class product_modelItem(
    val category: String,
    val description: String,
    val id: Int,
    val image: String,
    val price: Double,
    val rating: Rating,
    val title: String
)