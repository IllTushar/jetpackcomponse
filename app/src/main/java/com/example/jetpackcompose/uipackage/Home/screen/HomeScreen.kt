package com.example.jetpackcompose.uipackage.Home.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


import com.example.jetpackcompose.R
import com.example.jetpackcompose.uipackage.Home.model.Product

import com.example.jetpackcompose.uipackage.Home.viewmodel.product_view_model

import com.skydoves.landscapist.glide.GlideImage

@Composable
fun ProductList(
    productViewModel: product_view_model// ✅ use Hilt ViewModel
) {
    // Observe LiveData as Compose State
    val products by productViewModel.productList.observeAsState(emptyList())
    val error by productViewModel.error.observeAsState()

    when {
        error != null -> {
            Text(
                text = error ?: "Unknown error",
                color = Color.Red,
                modifier = Modifier.padding(16.dp)
            )
        }

        products.isEmpty() -> {
            // ✅ Show loading indicator while waiting for data
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        else -> {

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
            ) {
                items(products) { product ->
                    ProductCard(product)
                }
            }
        }
    }
}


@Composable
fun ProductCard(product: Product) {

    Card(
        modifier = Modifier
            .padding(4.dp)
            .size(150.dp),
        elevation = CardDefaults.cardElevation(5.dp),
        colors = CardDefaults.cardColors(containerColor = colorResource(id = R.color.white))
    ) {
        Column(
            modifier = Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GlideImage(
                imageModel = { product.image },
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape),
                loading = {
                    Box(
                        modifier = Modifier.size(80.dp), contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    }
                },
                failure = {
                    Image(
                        painter = painterResource(R.drawable.ic_launcher_background),
                        contentDescription = "Failed",
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                    )
                },
                previewPlaceholder = painterResource(id = R.drawable.ic_launcher_foreground)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.title,
                style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Bold)
            )
            Text(
                text = product.description,
                style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
            )
        }
    }
}

