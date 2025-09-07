package com.example.jetpackcompose

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NotificationLayout() {
    // only the that component rebuild which are shared count value¬
    val count = rememberSaveable { mutableStateOf(0) }
    Log.d("tag", "text1")
    Column(
//        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Notification(count.value) { count.value++ }
        Message(count.value)
    }
}

@Composable
fun Message(count: Int) {
    Text(text = "Number of Notification is send $count")
}

@Composable
fun Notification(count: Int, increment: () -> Int) {
    Text("Total count $count of Notification")
    Log.d("tag", "text")
    Button(
        onClick = {
            increment()
        }
    ) {
        Text(text = "Notification Send")
    }
}
