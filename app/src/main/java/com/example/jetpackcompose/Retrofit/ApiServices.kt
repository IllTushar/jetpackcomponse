package com.example.jetpackcompose.Retrofit


import com.example.jetpackcompose.uipackage.Home.model.Product
import retrofit2.Response
import retrofit2.http.GET

interface ApiServices {
    @GET("products")
    suspend fun products(): Response<List<Product>>
}