package com.example.myapplication2

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import android.widget.VideoView
import androidx.compose.foundation.layout.fillMaxSize
import com.example.myapplication2.ui.theme.MyApplication2Theme

class MediaPlayerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val videoName = intent.getStringExtra("video") ?: ""

        setContent {
            MyApplication2Theme {
                VideoPlayerScreen(videoName)
            }
        }
    }
}

@Composable
fun VideoPlayerScreen(videoName: String) {
    val context = LocalContext.current
    val videoUri = Uri.parse("android.resource://${context.packageName}/raw/$videoName")

    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { ctx ->
            VideoView(ctx).apply {
                setVideoURI(videoUri)
                start()
            }
        }
    )
}
