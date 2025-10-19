package com.example.jetpackcompose

import android.provider.ContactsContract.Profile
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.ElevatedCard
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcompose.data.user_profiles


@Composable
fun recyclerView() {
    LazyColumn(content = {
        items(getProfileList()) { item ->
            ProfileItem(item.image, item.name, item.description)
        }
    })
}

@Composable
fun ProfileItem(Image: Int, Title: String, Description: String) {
    Card(
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier
            .padding(5.dp)
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.white)
        )
    ) {

        Row(modifier = Modifier.padding(5.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(
                contentDescription = "Profile Image",
                painter = painterResource(Image),
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.size(10.dp))
            Column(verticalArrangement = Arrangement.Center) {
                Text(
                    text = Title, style = TextStyle(
                        fontSize = 14.sp, fontWeight = FontWeight.W500
                    )
                )
                Text(
                    text = Description, style = TextStyle(
                        fontSize = 11.sp, fontWeight = FontWeight.W500
                    )
                )
            }
        }
    }
}

fun getProfileList(): MutableList<user_profiles> {
    val profileList = mutableListOf<user_profiles>()
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Tushar Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Aman Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Neha Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Raju Gupta", "Android Dev"))
    profileList.add(
        user_profiles(
            R.drawable.ic_launcher_background,
            "Shreyansh Gupta",
            "Android Dev"
        )
    )
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohit Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Rohan Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Saman Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Naman Gupta", "Android Dev"))
    profileList.add(user_profiles(R.drawable.ic_launcher_background, "Del Gupta", "Android Dev"))

    return profileList
}