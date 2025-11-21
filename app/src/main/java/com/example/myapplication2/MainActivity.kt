package com.example.myapplication2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication2.ui.theme.MyApplication2Theme
import androidx.compose.runtime.Composable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplication2Theme {
                HomeScreen(
                    onProfile = { startActivity(Intent(this, ProfileActivity::class.java)) },
                    onSettings = { startActivity(Intent(this, SettingsActivity::class.java)) },
                    onTutorials = { startActivity(Intent(this, TutorialListActivity::class.java)) },
                    onMore = { startActivity(Intent(this, MoreActivity::class.java)) },

                    // NEW → open Video Player Activity
                    onPlayVideo = { startActivity(Intent(this, VideoPlayerActivity::class.java)) }
                )
            }
        }
    }
}

@Composable
fun HomeScreen(
    onProfile: () -> Unit,
    onSettings: () -> Unit,
    onTutorials: () -> Unit,
    onMore: () -> Unit,

    // NEW parameter
    onPlayVideo: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Home Screen", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(20.dp))

        Button(onClick = onProfile) { Text("Profile") }
        Spacer(Modifier.height(10.dp))

        Button(onClick = onSettings) { Text("Settings") }
        Spacer(Modifier.height(10.dp))

        Button(onClick = onTutorials) { Text("Open Tutorials") }
        Spacer(Modifier.height(10.dp))

        Button(onClick = onMore) { Text("More") }
        Spacer(Modifier.height(20.dp))

        // NEW BUTTON → opens your media player
        Button(onClick = onPlayVideo) {
            Text("Play Tutorial Video")
        }
    }
}
