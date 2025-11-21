package com.example.myapplication2

import android.net.Uri
import android.os.Bundle
import android.widget.MediaController
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.dp

class VideoPlayerActivity : ComponentActivity() {

    private var videoView: VideoView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            VideoPlayerScreen()
        }
    }

    @Composable
    fun VideoPlayerScreen() {
        val context = LocalContext.current
        var isPlaying by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Top
        ) {
            // AndroidView hosts VideoView
            AndroidView(
                factory = { ctx ->
                    VideoView(ctx).apply {
                        // Keep a reference to control later
                        videoView = this

                        // Add basic media controller
                        val mc = MediaController(ctx)
                        mc.setAnchorView(this)
                        setMediaController(mc)

                        // Load video from res/raw/tutorial.mp4
                        val uri = Uri.parse("android.resource://${ctx.packageName}/${R.raw.tutorial}")
                        setVideoURI(uri)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Button(onClick = {
                    videoView?.let {
                        if (!it.isPlaying) {
                            it.start()
                            isPlaying = true
                        }
                    }
                }) {
                    Text("Play")
                }

                Spacer(Modifier.width(12.dp))

                Button(onClick = {
                    videoView?.let {
                        if (it.isPlaying) {
                            it.pause()
                            isPlaying = false
                        }
                    }
                }) {
                    Text("Pause")
                }

                Spacer(Modifier.width(12.dp))

                Button(onClick = {
                    videoView?.let {
                        it.stopPlayback()
                        // reset to start
                        val uri = Uri.parse("android.resource://${context.packageName}/${R.raw.tutorial}")
                        it.setVideoURI(uri)
                        isPlaying = false
                    }
                }) {
                    Text("Stop")
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        videoView?.let {
            if (it.isPlaying) it.pause()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        videoView?.stopPlayback()
        videoView = null
    }
}
