package com.example.myapplication2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication2.ui.theme.MyApplication2Theme

data class Tutorial(val title: String, val url: String)

class TutorialListActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Your tutorial list
        val tutorialList = listOf(
            Tutorial("Beginner codding", "https://youtu.be/bJzb-RuUcMU"),
            Tutorial("Make an application using Kotlin", "https://youtu.be/BBWyXo-3JGQ"),
            Tutorial("Java codding", "https://youtu.be/eIrMbAQSU34")
        )

        setContent {
            MyApplication2Theme {
                TutorialListScreen(
                    tutorialList = tutorialList,
                    onItemClick = { selectedTutorial ->
                        val intent = Intent(this, TutorialDetailActivity::class.java)
                        intent.putExtra("title", selectedTutorial.title)
                        intent.putExtra("url", selectedTutorial.url)
                        startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun TutorialListScreen(
    tutorialList: List<Tutorial>,
    onItemClick: (Tutorial) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(tutorialList) { item ->
            TutorialCard(item) {
                onItemClick(item)
            }
        }
    }
}

@Composable
fun TutorialCard(tutorial: Tutorial, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .clickable { onClick() }
    ) {
        Text(
            text = tutorial.title,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(16.dp)
        )
    }
}
