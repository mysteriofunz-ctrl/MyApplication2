package com.example.myapplication2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.myapplication2.ui.theme.MyApplication2Theme

class CategoryDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val title = intent.getStringExtra("title") ?: "Tutorial"
        val video = intent.getStringExtra("video") ?: ""

        setContent {
            MyApplication2Theme {
                CategoryDetailScreen(title, video)
            }
        }
    }
}

@Composable
fun CategoryDetailScreen(title: String, video: String) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                val intent = Intent(context, MediaPlayerActivity::class.java)
                intent.putExtra("video", video)
                context.startActivity(intent)
            }
        ) {
            Text("Play Video")
        }
    }
}
