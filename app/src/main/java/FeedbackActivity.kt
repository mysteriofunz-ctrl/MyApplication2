package com.example.myapplication2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication2.ui.theme.MyApplication2Theme

class FeedbackActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplication2Theme {
                FeedbackScreen()
            }
        }
    }
}

@Composable
fun FeedbackScreen() {
    var rating by remember { mutableStateOf(0) }
    var feedback by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp)
    ) {
        Text("Feedback", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))

        Text("Rate this app:")
        Spacer(Modifier.height(10.dp))

        Row {
            (1..5).forEach { star ->
                IconButton(onClick = { rating = star }) {
                    Text(if (star <= rating) "⭐" else "☆", style = MaterialTheme.typography.headlineMedium)
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = feedback,
            onValueChange = { feedback = it },
            label = { Text("Your Feedback") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(onClick = { /* no backend needed */ }, modifier = Modifier.fillMaxWidth()) {
            Text("Submit")
        }
    }
}
