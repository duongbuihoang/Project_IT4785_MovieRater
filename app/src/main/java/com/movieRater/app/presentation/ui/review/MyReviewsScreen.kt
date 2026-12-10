package com.movieRater.app.presentation.ui.review

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.movieRater.app.domain.model.Review
import com.movieRater.app.presentation.theme.*
import com.movieRater.app.presentation.ui.common.LoadingView
import com.movieRater.app.presentation.ui.common.RatingBar
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun MyReviewsScreen(
    viewModel: MyReviewsViewModel = hiltViewModel(),
    onMovieClick: (Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .statusBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Surface)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text(
                text = "⭐ Đánh giá của tôi",
                style = MaterialTheme.typography.headlineMedium,
                color = OnBackground
            )
        }

        when {
            uiState.isLoading -> LoadingView()
            uiState.reviews.isEmpty() -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("📝", style = MaterialTheme.typography.headlineLarge)
                        Spacer(Modifier.height(8.dp))
                        Text("Bạn chưa có đánh giá nào", color = OnSurfaceVariant)
                        Spacer(Modifier.height(4.dp))
                        Text("Hãy đánh giá phim từ trang chi tiết", color = OnSurfaceVariant,
                            style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            else -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.reviews, key = { it.id }) { review ->
                        ReviewItem(
                            review = review,
                            onClick = { onMovieClick(review.movieId) },
                            onDelete = { viewModel.deleteReview(review.movieId) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ReviewItem(review: Review, onClick: () -> Unit, onDelete: () -> Unit) {
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Surface)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            val imageUrl = review.moviePosterPath?.let { "https://image.tmdb.org/t/p/w154$it" }
            AsyncImage(
                model = imageUrl,
                contentDescription = review.movieTitle,
                modifier = Modifier
                    .width(55.dp)
                    .height(82.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = review.movieTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = OnBackground,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                RatingBar(rating = review.rating, size = 16.dp)
                Spacer(Modifier.height(6.dp))
                Text(
                    text = review.reviewText,
                    style = MaterialTheme.typography.bodyLarge,
                    color = OnSurface,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = dateFormat.format(Date(review.updatedAt)),
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceVariant
                )
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Xóa", tint = Error)
            }
        }
    }
}
