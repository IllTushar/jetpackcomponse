package com.example.jetpackcompose.Retrofit

import com.example.jetpackcompose.uipackage.Home.model.product_model
import retrofit2.Response
import retrofit2.http.GET

interface ApiServices {
    @GET("products")
    suspend fun products(): Response<product_model>
}