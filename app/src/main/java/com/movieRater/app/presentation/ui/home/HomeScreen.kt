package com.movieRater.app.presentation.ui.home

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.movieRater.app.domain.model.Movie
import com.movieRater.app.domain.model.MovieCategory
import com.movieRater.app.presentation.theme.*
import com.movieRater.app.presentation.ui.common.ErrorView
import com.movieRater.app.presentation.ui.common.LoadingView
import com.movieRater.app.presentation.ui.common.RatingBar

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onMovieClick: (Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        // App Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Surface)
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text(
                text = "🎬 MovieRater",
                style = MaterialTheme.typography.headlineMedium,
                color = Primary
            )
        }

        // Category Tabs
        CategoryTabRow(
            selected = uiState.selectedCategory,
            onSelect = viewModel::selectCategory
        )

        when {
            uiState.isLoading -> LoadingView()
            uiState.error != null -> ErrorView(
                message = uiState.error!!,
                onRetry = { viewModel.loadMovies() }
            )
            else -> MovieGrid(movies = uiState.movies, onMovieClick = onMovieClick)
        }
    }
}

@Composable
fun CategoryTabRow(selected: MovieCategory, onSelect: (MovieCategory) -> Unit) {
    val categories = listOf(
        MovieCategory.POPULAR to "Phổ biến",
        MovieCategory.TOP_RATED to "Top đánh giá",
        MovieCategory.NOW_PLAYING to "Đang chiếu",
        MovieCategory.UPCOMING to "Sắp ra mắt"
    )
    ScrollableTabRow(
        selectedTabIndex = categories.indexOfFirst { it.first == selected },
        containerColor = Surface,
        contentColor = Primary,
        edgePadding = 8.dp
    ) {
        categories.forEachIndexed { index, (cat, label) ->
            Tab(
                selected = selected == cat,
                onClick = { onSelect(cat) },
                text = {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (selected == cat) Primary else OnSurfaceVariant
                    )
                }
            )
        }
    }
}

@Composable
fun MovieGrid(movies: List<Movie>, onMovieClick: (Int) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(movies) { movie ->
            MovieCard(movie = movie, onClick = { onMovieClick(movie.id) })
        }
    }
}

@Composable
fun MovieCard(movie: Movie, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.67f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Poster
            val imageUrl = movie.posterPath?.let {
                "https://image.tmdb.org/t/p/w342$it"
            }
            AsyncImage(
                model = imageUrl,
                contentDescription = movie.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            // Gradient overlay at bottom
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.85f))
                        )
                    )
                    .padding(8.dp)
            ) {
                Column {
                    Text(
                        text = movie.title,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("⭐", style = MaterialTheme.typography.labelSmall)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = String.format("%.1f", movie.voteAverage),
                            style = MaterialTheme.typography.labelSmall,
                            color = StarColor
                        )
                    }
                }
            }
        }
    }
}
