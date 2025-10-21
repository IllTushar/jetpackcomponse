package com.example.jetpackcompose.Screens.product_cache.model

data class ProductModel(
    val id: Int,
    val title: String,
    val price: String,
    val description: String,
    val category: String,
    val image: String,
    val rating: Rating
)

data class Rating(
    val rate: Float,
    val count: Int
)