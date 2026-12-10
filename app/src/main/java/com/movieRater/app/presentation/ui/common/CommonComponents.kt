package com.movieRater.app.presentation.ui.common

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.movieRater.app.presentation.theme.Primary
import com.movieRater.app.presentation.theme.StarColor

@Composable
fun LoadingView(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = Primary)
    }
}

@Composable
fun ErrorView(
    message: String,
    onRetry: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("⚠️", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Có lỗi xảy ra",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (onRetry != null) {
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = Primary)
            ) {
                Text("Thử lại")
            }
        }
    }
}

@Composable
fun RatingBar(
    rating: Float,
    maxRating: Int = 5,
    size: Dp = 20.dp,
    onRatingChanged: ((Float) -> Unit)? = null
) {
    Row {
        for (i in 1..maxRating) {
            val starIcon = when {
                i <= rating -> "⭐"
                i - 0.5f <= rating -> "🌟"
                else -> "☆"
            }
            if (onRatingChanged != null) {
                TextButton(
                    onClick = { onRatingChanged(i.toFloat()) },
                    contentPadding = PaddingValues(2.dp),
                    modifier = Modifier.size(size + 16.dp)
                ) {
                    Text(starIcon, style = MaterialTheme.typography.bodyLarge.copy(fontSize = with(androidx.compose.ui.platform.LocalDensity.current) { size.toSp() }))
                }
            } else {
                Text(
                    text = starIcon,
                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = with(androidx.compose.ui.platform.LocalDensity.current) { size.toSp() })
                )
            }
        }
    }
}

@Composable
fun GenreChip(name: String) {
    Surface(
        shape = MaterialTheme.shapes.small,
        color = Primary.copy(alpha = 0.15f),
        modifier = Modifier.padding(2.dp)
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.labelSmall,
            color = Primary,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}
