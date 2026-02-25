package com.example.spaceflight

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
    val state by viewModel.spaceFlightState.collectAsStateWithLifecycle<SpaceFlightState>()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (val current = state) {
            is SpaceFlightState.Loading -> {
                CircularProgressIndicator()
            }

            is SpaceFlightState.Error -> {
                Text(
                    text = current.message ?: "Something went wrong",
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 18.sp
                )
            }

            is SpaceFlightState.Success -> {
                if (current.articles.isEmpty()) {
                    Text("No articles found")
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(current.articles) { article ->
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
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = article.image_url ?: "https://placehold.co/120x120?text=No+Image",
                contentDescription = "Image for ${article.title}",
                modifier = Modifier
                    .size(100.dp)
                    .padding(end = 16.dp)
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = article.title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                article.summary?.takeIf { it.isNotBlank() }?.let { summary ->
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = summary,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                article.authors?.takeIf { it.isNotEmpty() }?.let { authorsList ->
                    Spacer(modifier = Modifier.height(6.dp))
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
                authors = listOf(Author(name = "Elon Musk", socials = ""))
            )
        )
    }
}