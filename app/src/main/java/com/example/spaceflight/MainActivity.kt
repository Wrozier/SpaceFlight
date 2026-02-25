package com.example.spaceflight

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.spaceflight.model.Article
import com.example.spaceflight.model.Author
import com.example.spaceflight.ui.theme.SpaceFlightTheme
import com.example.spaceflight.viewmodel.SpaceFlightState
import com.example.spaceflight.viewmodel.SpaceFlightViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: SpaceFlightViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SpaceFlightTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArticleListScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ArticleListScreen(
    viewModel: SpaceFlightViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.spaceFlightState.collectAsStateWithLifecycle()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (val currentState = state) {
            SpaceFlightState.Loading -> CircularProgressIndicator()

            is SpaceFlightState.Error -> {
                Text(
                    text = currentState.message ?: "Error occurred",
                    color = MaterialTheme.colorScheme.error
                )
            }

            is SpaceFlightState.Success -> {
                val articles = currentState.articles
                if (articles.isEmpty()) {
                    Text("No articles found")
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(articles) { article ->
                            ArticleCard(article = article)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ArticleCard(
    article: Article,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = article.image_url ?: "https://placehold.co/120x120?text=No+Image",
                contentDescription = article.title,
                modifier = Modifier.size(100.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = article.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                article.summary?.let { summary ->
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = summary,
                        fontSize = 14.sp,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                article.authors?.takeIf { it.isNotEmpty() }?.let { authorsList ->
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = authorsList.joinToString(" • ") { it.name },
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArticleCardPreview() {
    SpaceFlightTheme {
        ArticleCard(
            article = Article(
                id = 1234,
                title = "SpaceX Successfully Launches Starship Flight 7",
                url = "https://example.com",
                image_url = "https://example.com/starship.jpg",
                summary = "The vehicle reached orbital velocity before performing a controlled splashdown...",
                published_at = "2025-11-15T14:30:00Z",
                authors = listOf(Author(name = "Elon Musk"))
            )
        )
    }
}
