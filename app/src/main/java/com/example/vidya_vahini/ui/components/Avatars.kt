package com.example.vidya_vahini.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import coil.compose.AsyncImage
import com.example.vidya_vahini.ui.theme.StrokeWidth
import com.example.vidya_vahini.ui.theme.White

/**
 * Standardized User Avatar component for VidyaVahini.
 * Supports both network images and fallback initials.
 */
@Composable
fun UserAvatar(
    name: String,
    photoUrl: String? = null,
    size: Dp,
    borderColor: Color = MaterialTheme.colorScheme.primary,
    backgroundColor: Color = White.copy(alpha = 0.2f)
) {
    Surface(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .border(StrokeWidth.medium, borderColor.copy(alpha = 0.4f), CircleShape),
        color = backgroundColor
    ) {
        Box(contentAlignment = Alignment.Center) {
            if (!photoUrl.isNullOrEmpty()) {
                AsyncImage(
                    model = photoUrl,
                    contentDescription = "User Photo",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Text(
                    text = name.firstOrNull()?.toString()?.uppercase() ?: "?",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Black,
                        color = borderColor
                    )
                )
            }
        }
    }
}
