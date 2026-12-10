package com.movieRater.app.presentation.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.movieRater.app.presentation.theme.*

@Composable
fun ProfileScreen() {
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
                text = "👤 Hồ sơ",
                style = MaterialTheme.typography.headlineMedium,
                color = OnBackground
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(SurfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    tint = OnSurfaceVariant,
                    modifier = Modifier.size(60.dp)
                )
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Khách",
                style = MaterialTheme.typography.titleLarge,
                color = OnBackground
            )
            Text(
                text = "Đăng nhập để đồng bộ dữ liệu",
                style = MaterialTheme.typography.bodyMedium,
                color = OnSurfaceVariant
            )
            Spacer(Modifier.height(24.dp))

            // Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ProfileInfoRow(icon = Icons.Default.Info, label = "Phiên bản", value = "1.0.0")
                    HorizontalDivider(color = SurfaceVariant, modifier = Modifier.padding(vertical = 8.dp))
                    ProfileInfoRow(icon = Icons.Default.Movie, label = "Nguồn dữ liệu", value = "TMDB API")
                    HorizontalDivider(color = SurfaceVariant, modifier = Modifier.padding(vertical = 8.dp))
                    ProfileInfoRow(icon = Icons.Default.Language, label = "Ngôn ngữ", value = "Tiếng Việt")
                }
            }
            Spacer(Modifier.height(24.dp))

            // Attribution
            Text(
                text = "Dữ liệu được cung cấp bởi",
                style = MaterialTheme.typography.bodyMedium,
                color = OnSurfaceVariant
            )
            Text(
                text = "The Movie Database (TMDB)",
                style = MaterialTheme.typography.titleMedium,
                color = Secondary
            )
        }
    }
}

@Composable
fun ProfileInfoRow(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Primary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        Text(label, style = MaterialTheme.typography.bodyLarge, color = OnSurface, modifier = Modifier.weight(1f))
        Text(value, style = MaterialTheme.typography.bodyMedium, color = OnSurfaceVariant)
    }
}
