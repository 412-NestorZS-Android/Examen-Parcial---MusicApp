package com.example.nzaragozamusicapp.ui.screens.home

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nzaragozamusicapp.data.model.Album
import com.example.nzaragozamusicapp.data.repository.AlbumRepository
import com.example.nzaragozamusicapp.ui.components.AlbumCard
import com.example.nzaragozamusicapp.ui.components.MiniPlayer
import com.example.nzaragozamusicapp.ui.components.RecentlyPlayedItem
import com.example.nzaragozamusicapp.ui.theme.DarkBackground
import com.example.nzaragozamusicapp.ui.theme.ErrorRed
import com.example.nzaragozamusicapp.ui.theme.GradientEnd
import com.example.nzaragozamusicapp.ui.theme.GradientMiddle
import com.example.nzaragozamusicapp.ui.theme.GradientStart
import com.example.nzaragozamusicapp.ui.theme.PurpleGlow
import com.example.nzaragozamusicapp.ui.theme.PurpleLight
import com.example.nzaragozamusicapp.ui.theme.PurplePrimary
import com.example.nzaragozamusicapp.ui.theme.TextMuted
import com.example.nzaragozamusicapp.ui.theme.TextPrimary
import com.example.nzaragozamusicapp.ui.theme.TextSecondary

/**
 * Home screen composable displaying:
 * - Header with greeting and user name
 * - Gradient background at top
 * - Horizontal album section (LazyRow)
 * - Recently Played section (LazyColumn)
 * - Fixed mini player at bottom
 */
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nzaragozamusicapp.ui.screens.home.HomeViewModel

@Composable
fun HomeScreen(
    onAlbumClick: (Album) -> Unit,
    currentAlbum: Album?,
    isPlaying: Boolean,
    onPlayPauseClick: () -> Unit,
    onAlbumSelected: (Album) -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val albums by viewModel.albumState
    val isLoading by viewModel.isLoading
    val errorMessage by viewModel.errorMessage

    Log.d("STATE", "Albums size: ${albums.size}")

    LaunchedEffect(Unit) {
        Log.d("STATE", "Cargando datos...")
        viewModel.loadAlbums()
    }

    LaunchedEffect(albums) {
        if (currentAlbum == null && albums.isNotEmpty()) {
            onAlbumSelected(albums.first())
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top gradient overlay
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                GradientStart.copy(alpha = 0.4f),
                                GradientMiddle.copy(alpha = 0.2f),
                                GradientEnd
                            )
                        )
                    )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 48.dp, start = 20.dp, end = 20.dp)
                ) {
                    // Header row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Greeting
                        Column {
                            Text(
                                text = "Hola, buenas tardes 👋",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "NZaragoza",
                                style = MaterialTheme.typography.headlineLarge,
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        // Action buttons
                        Row {
                            IconButton(
                                onClick = { },
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(
                                        color = PurplePrimary.copy(alpha = 0.2f),
                                        shape = CircleShape
                                    )
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Search,
                                    contentDescription = "Search",
                                    tint = PurpleLight,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            IconButton(
                                onClick = { },
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(
                                        color = PurplePrimary.copy(alpha = 0.2f),
                                        shape = CircleShape
                                    )
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Notifications,
                                    contentDescription = "Notifications",
                                    tint = PurpleLight,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Section Title: Albums
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.MusicNote,
                                contentDescription = null,
                                tint = PurpleGlow,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Albums",
                                style = MaterialTheme.typography.headlineMedium,
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "Ver todo",
                            style = MaterialTheme.typography.labelLarge,
                            color = PurpleLight
                        )
                    }
                }
            }

            // Content
            when {
                isLoading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = PurplePrimary,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }

                errorMessage != null -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "⚠️ Error",
                                style = MaterialTheme.typography.headlineMedium,
                                color = ErrorRed
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = errorMessage ?: "",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(bottom = 80.dp)
                    ) {
                        // Horizontal Album Row
                        item {
                            AnimatedVisibility(
                                visible = albums.isNotEmpty(),
                                enter = fadeIn() + slideInVertically()
                            ) {
                                LazyRow(
                                    contentPadding = PaddingValues(horizontal = 20.dp),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    items(albums) { album ->
                                        AlbumCard(
                                            album = album,
                                            onClick = {
                                                onAlbumSelected(album)
                                                onAlbumClick(album)
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        // Recently Played Section Title
                        item {
                            Spacer(modifier = Modifier.height(28.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "🕐",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Recently Played",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                        }

                        // Recently Played Items (vertical)
                        itemsIndexed(albums.reversed()) { index, album ->
                            AnimatedVisibility(
                                visible = true,
                                enter = fadeIn() + slideInVertically(
                                    initialOffsetY = { it * (index + 1) }
                                )
                            ) {
                                RecentlyPlayedItem(
                                    album = album,
                                    onClick = {
                                        onAlbumSelected(album)
                                        onAlbumClick(album)
                                    },
                                    modifier = Modifier.padding(
                                        horizontal = 20.dp,
                                        vertical = 6.dp
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }

        // Mini Player (fixed at bottom)
        MiniPlayer(
            album = currentAlbum,
            isPlaying = isPlaying,
            onPlayPauseClick = onPlayPauseClick,
            onPlayerClick = {
                currentAlbum?.let { onAlbumClick(it) }
            },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
