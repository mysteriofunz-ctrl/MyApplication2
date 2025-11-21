package com.example.myapplication2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication2.ui.theme.MyApplication2Theme

class MoreActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplication2Theme {
                MoreScreen(
                    onAbout = { startActivity(Intent(this, AboutActivity::class.java)) },
                    onHelp = { startActivity(Intent(this, HelpActivity::class.java)) },
                    onCategory = { startActivity(Intent(this, CategoryActivity::class.java)) },
                    onFeedback = { startActivity(Intent(this, FeedbackActivity::class.java)) }
                )
            }
        }
    }
}

@Composable
fun MoreScreen(onAbout: () -> Unit, onHelp: () -> Unit, onCategory: () -> Unit, onFeedback: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("More Options", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))

        Button(onClick = onCategory, modifier = Modifier.fillMaxWidth()) {
            Text("Tutorial Categories")
        }
        Spacer(Modifier.height(10.dp))

        Button(onClick = onHelp, modifier = Modifier.fillMaxWidth()) {
            Text("Help & FAQ")
        }
        Spacer(Modifier.height(10.dp))

        Button(onClick = onAbout, modifier = Modifier.fillMaxWidth()) {
            Text("About This App")
        }
        Spacer(Modifier.height(10.dp))

        Button(onClick = onFeedback, modifier = Modifier.fillMaxWidth()) {
            Text("Feedback")
        }
    }
}
