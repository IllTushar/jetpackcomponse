package com.example.jetpackcompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpackcompose.data.user_profiles

@Preview(showSystemUi = true)
@Composable
fun RecyclerView() {
    LazyColumn {
        items(getUsers()) { item ->
            Row(
                modifier = Modifier.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = item.image),
                    contentDescription = null,
                    modifier = Modifier
                        .size(64.dp) // image size
                        .clip(CircleShape) // make it round
                )
                Column(
                    modifier = Modifier.padding(start = 16.dp)
                ) {

                    Text(
                        text = item.name,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                    Text(
                        text = item.description,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }

            }
        }
    }
}


fun getUsers(): List<user_profiles> {
    return listOf(
        user_profiles(R.drawable.ic_launcher_background, "Tushar Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Aman Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Rohan Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Ronak Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Naman Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Nitika Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Shreyansh Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Neha Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Suman Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Hitesh Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Rohan Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Ronak Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Naman Gupta", "IT Professional"),
        user_profiles(R.drawable.ic_launcher_background, "Nitika Gupta", "IT Professional")
    )
}