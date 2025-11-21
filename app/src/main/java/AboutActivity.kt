package com.example.myapplication2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication2.ui.theme.MyApplication2Theme

class AboutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplication2Theme {
                AboutScreen()
            }
        }
    }
}

@Composable
fun AboutScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp)
    ) {
        Text("About This App", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))

        Text("This app was created to help users improve their digital literacy.")
        Spacer(Modifier.height(10.dp))

        Text("Version: 1.0.0")
        Spacer(Modifier.height(10.dp))

        Text("Developed by Group 12 – Digital Literacy Project")
        Spacer(Modifier.height(10.dp))

        Text("Supported Goal: SDG 4 – Quality Education")
    }
}
