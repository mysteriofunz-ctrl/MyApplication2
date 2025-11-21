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

class TutorialDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val title = intent.getStringExtra("title") ?: "Tutorial"
        val url = intent.getStringExtra("url") ?: ""

        setContent {
            MyApplication2Theme {
                DetailScreen(title)
            }
        }
    }
}

@Composable
fun DetailScreen(title: String) {

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(20.dp))

        // ★ This button now opens YOUR media player
        Button(
            onClick = {
                val intent = Intent(context, VideoPlayerActivity::class.java)
                context.startActivity(intent)
            }
        ) {
            Text("Play Tutorial Video")
        }
    }
}
