package com.example.jetpackcompose.uipackage.Home.screen.component

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompose.R
import com.example.jetpackcompose.uipackage.Home.viewmodel.product_view_model




@Composable
fun AddTOCart() {
    Button(
        onClick = { /* TODO: handle click */ },
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Text(
            text = "Add To Cart", color = MaterialTheme.colorScheme.onPrimary, // ✅ color set here
            style = MaterialTheme.typography.titleMedium.copy(
                fontSize = 18.sp, fontWeight = FontWeight.Bold
            )
        )
    }
}


@Preview
@Composable
fun IncreaseQuantity() {
    Row(
        verticalAlignment = Alignment.CenterVertically, // ✅ vertical centering of children
        horizontalArrangement = Arrangement.SpaceBetween, // optional
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(color = colorResource(id = R.color.purple_500))
            .padding(8.dp)

    ) {
        Image(
            painter = painterResource(R.drawable.minus), contentDescription = "Minus",
            modifier = Modifier
                .weight(1f)
                .size(24.dp)
        )
        Text(
            text = "0",
            style = TextStyle(
                fontSize = 15.sp,
                fontWeight = FontWeight.W500,
                color = Color.White,
                textAlign = TextAlign.Center
            ),
            modifier = Modifier
                .weight(2f)
                .size(24.dp)
        )

        Image(
            painter = painterResource(R.drawable.add), contentDescription = "Add",
            modifier = Modifier
                .weight(1f)
                .size(24.dp)
        )

    }
}