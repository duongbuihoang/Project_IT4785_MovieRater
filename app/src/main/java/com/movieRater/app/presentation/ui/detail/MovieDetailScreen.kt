package com.movieRater.app.presentation.ui.detail

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.movieRater.app.domain.model.Cast
import com.movieRater.app.domain.model.Movie
import com.movieRater.app.domain.model.MovieDetail
import com.movieRater.app.presentation.theme.*
import com.movieRater.app.presentation.ui.common.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailScreen(
    movieId: Int,
    viewModel: MovieDetailViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onMovieClick: (Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(movieId) { viewModel.loadMovie(movieId) }

    Box(modifier = Modifier.fillMaxSize().background(Background)) {
        when {
            uiState.isLoading -> LoadingView()
            uiState.error != null -> ErrorView(message = uiState.error!!)
            uiState.movieDetail != null -> {
                val detail = uiState.movieDetail!!
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    // Backdrop + Overlay
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(280.dp)
                    ) {
                        val backdropUrl = detail.backdropPath?.let {
                            "https://image.tmdb.org/t/p/w780$it"
                        } ?: detail.posterPath?.let {
                            "https://image.tmdb.org/t/p/w342$it"
                        }
                        AsyncImage(
                            model = backdropUrl,
                            contentDescription = detail.title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        // Gradient
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color.Black.copy(0.3f), Background)
                                    )
                                )
                        )
                        // Back button
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .statusBarsPadding()
                                .padding(8.dp)
                                .clip(CircleShape)
                                .background(Color.Black.copy(0.5f))
                        ) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Quay lại",
                                tint = Color.White
                            )
                        }
                    }

                    // Info section
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        Spacer(Modifier.height(16.dp))

                        // Title + Favorite
                        Row(verticalAlignment = Alignment.Top) {
                            Text(
                                text = detail.title,
                                style = MaterialTheme.typography.headlineMedium,
                                color = OnBackground,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(8.dp))
                            IconButton(onClick = viewModel::toggleFavorite) {
                                Icon(
                                    if (uiState.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Yêu thích",
                                    tint = if (uiState.isFavorite) Primary else OnSurfaceVariant,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }

                        // Tagline
                        detail.tagline?.takeIf { it.isNotBlank() }?.let {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "\"$it\"",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Secondary
                            )
                        }

                        Spacer(Modifier.height(12.dp))

                        // Meta info row
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Rating
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = String.format("%.1f", detail.voteAverage),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = StarColor
                                )
                                Text("TMDB", style = MaterialTheme.typography.labelSmall, color = OnSurfaceVariant)
                            }
                            VerticalDivider(modifier = Modifier.height(40.dp), color = SurfaceVariant)
                            // Year
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = detail.releaseDate.take(4).ifBlank { "N/A" },
                                    style = MaterialTheme.typography.titleMedium,
                                    color = OnBackground
                                )
                                Text("Năm", style = MaterialTheme.typography.labelSmall, color = OnSurfaceVariant)
                            }
                            // Runtime
                            detail.runtime?.let { rt ->
                                VerticalDivider(modifier = Modifier.height(40.dp), color = SurfaceVariant)
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "${rt / 60}h ${rt % 60}m",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = OnBackground
                                    )
                                    Text("Thời lượng", style = MaterialTheme.typography.labelSmall, color = OnSurfaceVariant)
                                }
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        // Genres
                        if (detail.genres.isNotEmpty()) {
                            Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                                detail.genres.forEach { genre -> GenreChip(genre) }
                            }
                            Spacer(Modifier.height(12.dp))
                        }

                        // Overview
                        Text(
                            text = "📝 Nội dung",
                            style = MaterialTheme.typography.titleMedium,
                            color = OnBackground
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = detail.overview.ifBlank { "Không có mô tả." },
                            style = MaterialTheme.typography.bodyLarge,
                            color = OnSurface
                        )

                        Spacer(Modifier.height(20.dp))

                        // User Review Section
                        UserReviewSection(
                            userReview = uiState.userReview,
                            onWriteReview = viewModel::showReviewDialog,
                            onEditReview = viewModel::showReviewDialog,
                            onDeleteReview = viewModel::deleteReview
                        )

                        Spacer(Modifier.height(20.dp))

                        // Trailer button
                        val trailer = uiState.videos.firstOrNull {
                            it.site == "YouTube" && it.type == "Trailer"
                        } ?: uiState.videos.firstOrNull { it.site == "YouTube" }

                        if (trailer != null) {
                            Button(
                                onClick = {
                                    val intent = Intent(
                                        Intent.ACTION_VIEW,
                                        Uri.parse("https://www.youtube.com/watch?v=${trailer.key}")
                                    )
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = Primary),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Default.PlayArrow, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("▶ Xem Trailer")
                            }
                            Spacer(Modifier.height(20.dp))
                        }

                        // Cast
                        if (uiState.cast.isNotEmpty()) {
                            Text(
                                text = "🎬 Diễn viên",
                                style = MaterialTheme.typography.titleMedium,
                                color = OnBackground
                            )
                            Spacer(Modifier.height(12.dp))
                            CastRow(cast = uiState.cast)
                            Spacer(Modifier.height(20.dp))
                        }

                        // Similar Movies
                        if (uiState.similarMovies.isNotEmpty()) {
                            Text(
                                text = "🎬 Phim tương tự",
                                style = MaterialTheme.typography.titleMedium,
                                color = OnBackground
                            )
                            Spacer(Modifier.height(12.dp))
                            SimilarMoviesRow(
                                movies = uiState.similarMovies,
                                onMovieClick = onMovieClick
                            )
                            Spacer(Modifier.height(24.dp))
                        }
                    }
                }
            }
        }
    }

    // Review Dialog
    if (uiState.showReviewDialog) {
        ReviewDialog(
            existing = uiState.userReview,
            onDismiss = viewModel::hideReviewDialog,
            onSave = viewModel::saveReview
        )
    }
}

@Composable
fun UserReviewSection(
    userReview: com.movieRater.app.domain.model.Review?,
    onWriteReview: () -> Unit,
    onEditReview: () -> Unit,
    onDeleteReview: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "⭐ Đánh giá của bạn",
                style = MaterialTheme.typography.titleMedium,
                color = OnBackground
            )
            if (userReview == null) {
                TextButton(onClick = onWriteReview) {
                    Text("Viết review", color = Primary)
                }
            } else {
                Row {
                    TextButton(onClick = onEditReview) { Text("Sửa", color = Secondary) }
                    TextButton(onClick = onDeleteReview) { Text("Xóa", color = Error) }
                }
            }
        }

        if (userReview != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceVariant)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    RatingBar(rating = userReview.rating)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = userReview.reviewText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = OnSurface
                    )
                }
            }
        } else {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onWriteReview),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceVariant)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Chạm để viết review phim này", color = OnSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun ReviewDialog(
    existing: com.movieRater.app.domain.model.Review?,
    onDismiss: () -> Unit,
    onSave: (Float, String) -> Unit
) {
    var rating by remember { mutableFloatStateOf(existing?.rating ?: 0f) }
    var text by remember { mutableStateOf(existing?.reviewText ?: "") }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Surface)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (existing == null) "Viết Review" else "Sửa Review",
                    style = MaterialTheme.typography.titleLarge,
                    color = OnBackground
                )
                Spacer(Modifier.height(16.dp))

                Text("Chọn số sao:", style = MaterialTheme.typography.bodyMedium, color = OnSurfaceVariant)
                Spacer(Modifier.height(8.dp))
                RatingBar(
                    rating = rating,
                    size = 32.dp,
                    onRatingChanged = { rating = it }
                )
                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    placeholder = { Text("Nhập nhận xét của bạn...", color = OnSurfaceVariant) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Primary,
                        unfocusedBorderColor = SurfaceVariant,
                        focusedTextColor = OnBackground,
                        unfocusedTextColor = OnBackground
                    ),
                    maxLines = 5
                )
                Spacer(Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        border = BorderStroke(1.dp, SurfaceVariant)
                    ) {
                        Text("Hủy", color = OnSurfaceVariant)
                    }
                    Button(
                        onClick = {
                            if (rating > 0 && text.isNotBlank()) onSave(rating, text)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        enabled = rating > 0 && text.isNotBlank()
                    ) {
                        Text("Lưu")
                    }
                }
            }
        }
    }
}

@Composable
fun CastRow(cast: List<Cast>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 2.dp)
    ) {
        items(cast) { actor ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.width(80.dp)
            ) {
                val profileUrl = actor.profilePath?.let { "https://image.tmdb.org/t/p/w185$it" }
                AsyncImage(
                    model = profileUrl,
                    contentDescription = actor.name,
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .background(SurfaceVariant),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = actor.name,
                    style = MaterialTheme.typography.labelSmall,
                    color = OnBackground,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = actor.character,
                    style = MaterialTheme.typography.labelSmall,
                    color = OnSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun SimilarMoviesRow(movies: List<Movie>, onMovieClick: (Int) -> Unit) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 2.dp)
    ) {
        items(movies) { movie ->
            Column(
                modifier = Modifier
                    .width(120.dp)
                    .clickable { onMovieClick(movie.id) }
            ) {
                val posterUrl = movie.posterPath?.let { "https://image.tmdb.org/t/p/w185$it" }
                AsyncImage(
                    model = posterUrl,
                    contentDescription = movie.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(SurfaceVariant),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.labelSmall,
                    color = OnBackground,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "⭐ ${String.format("%.1f", movie.voteAverage)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = StarColor
                )
            }
        }
    }
}
