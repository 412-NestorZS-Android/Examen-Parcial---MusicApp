package com.example.nzaragozamusicapp.ui.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.nzaragozamusicapp.ui.theme.CardWhite
import com.example.nzaragozamusicapp.ui.theme.PurplePrimary
import com.example.nzaragozamusicapp.ui.theme.TextMuted
import com.example.nzaragozamusicapp.ui.theme.TextPrimary
import com.example.nzaragozamusicapp.ui.theme.TextSecondary

@Composable
fun TrackItem(
    trackNumber: Int,
    trackName: String,
    artist: String,
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    // PARTE 2: VALIDAR URL
    if (imageUrl.isBlank()) {
        Log.e("IMAGE_ERROR", "URL vacía")
    } else {
        Log.d("IMAGE_OK", imageUrl)
    }
    
    val finalImageUrl = if (imageUrl.isBlank()) {
        ""
    } else if (imageUrl.startsWith("http")) {
        imageUrl
    } else {
        "https://musicapi.pjasoft.com${if (imageUrl.startsWith("/")) imageUrl else "/$imageUrl"}"
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$trackNumber",
                style = MaterialTheme.typography.titleMedium,
                color = TextMuted,
                modifier = Modifier.padding(end = 12.dp)
            )

            // Implementación correcta con Coil
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(finalImageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = trackName,
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop,
                error = painterResource(android.R.drawable.ic_menu_report_image),
                placeholder = painterResource(android.R.drawable.ic_menu_gallery)
            )

            Column(
                modifier = Modifier
                    .padding(start = 12.dp)
                    .weight(1f)
            ) {
                Text(
                    text = trackName,
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = artist,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
