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

data class CategoryItem(val title: String, val resId: Int)

class CategoryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Map each category to a local video resource in res/raw
        val categories = listOf(
            CategoryItem("Smartphone Basics", R.raw.tutorial),
            CategoryItem("Internet Safety", R.raw.tutorial),
            CategoryItem("Email Tutorials", R.raw.tutorial),
            CategoryItem("Social Media Basics", R.raw.tutorial),
            CategoryItem("Using Mobile Apps", R.raw.tutorial)
        )

        setContent {
            MyApplication2Theme {
                CategoryScreen(categories) { selected ->
                    // Start VideoPlayerActivity and pass resource id
                    val intent = Intent(this, VideoPlayerActivity::class.java).apply {
                        putExtra("video_res", selected.resId)
                    }
                    startActivity(intent)
                }
            }
        }
    }
}

@Composable
fun CategoryScreen(
    categories: List<CategoryItem>,
    onCategoryClick: (CategoryItem) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        items(categories) { category ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { onCategoryClick(category) }
            ) {
                Text(
                    text = category.title,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
