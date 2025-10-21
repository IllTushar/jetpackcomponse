package com.example.jetpackcompose.uipackage.Home.model


data class Product(
    var category: String = "",
    var description: String = "",
    var id: Int = 0,
    var image: String = "",
    var rating: Rating = Rating(),
    var title: String = ""
)

data class Rating(
    var count: Int = 0,
    var rating: Double = 0.0
)
