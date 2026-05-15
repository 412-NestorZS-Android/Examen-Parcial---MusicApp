package com.example.nzaragozamusicapp.ui.screens.detail

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.nzaragozamusicapp.data.model.Album
import com.example.nzaragozamusicapp.data.repository.AlbumRepository
import com.example.nzaragozamusicapp.data.repository.TrackProvider
import com.example.nzaragozamusicapp.ui.components.MiniPlayer
import com.example.nzaragozamusicapp.ui.components.TrackItem
import com.example.nzaragozamusicapp.ui.theme.*

@Composable
fun DetailScreen(
    albumId: String,
    onBackClick: () -> Unit,
    currentAlbum: Album?,
    isPlaying: Boolean,
    onPlayPauseClick: () -> Unit,
    onAlbumSelected: (Album) -> Unit
) {
    Log.d("NAVIGATION", "Album ID recibido: $albumId")

    val repository = remember { AlbumRepository() }
    var album by remember { mutableStateOf<Album?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // PARTE 4: ASEGURAR RENDER - Forzar carga
    LaunchedEffect(albumId) {
        isLoading = true
        errorMessage = null
        val result = repository.getAlbumById(albumId)
        result.onSuccess { fetchedAlbum ->
            album = fetchedAlbum
            onAlbumSelected(fetchedAlbum)
            Log.d("API_RESPONSE", "Detail: $fetchedAlbum")
            isLoading = false
        }.onFailure { error ->
            errorMessage = error.message ?: "Error al cargar el álbum"
            isLoading = false
        }
    }

    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = PurplePrimary)
                }
            }

            errorMessage != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "⚠️ Error", color = ErrorRed)
                        Text(text = errorMessage ?: "", color = TextSecondary)
                    }
                }
            }

            album != null -> {
                val currentAlbumData = album!!
                
                // PARTE 2: ARREGLAR IMÁGENES - Validar URL
                if (currentAlbumData.image.isNullOrBlank()) {
                    Log.e("IMAGE_ERROR", "URL vacía")
                } else {
                    Log.d("IMAGE_OK", currentAlbumData.image!!)
                }

                val imageUrl = if (currentAlbumData.image.isNullOrBlank()) {
                    ""
                } else if (currentAlbumData.image!!.startsWith("http")) {
                    currentAlbumData.image!!
                } else {
                    "https://musicapi.pjasoft.com${if (currentAlbumData.image!!.startsWith("/")) currentAlbumData.image!! else "/${currentAlbumData.image}"}"
                }

                val tracks = remember(currentAlbumData.artist) {
                    TrackProvider.getTracksByArtist(currentAlbumData.artist)
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 90.dp)
                ) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(340.dp)
                        ) {
                            // Implementación correcta con Coil
                            AsyncImage(
                                model = ImageRequest.Builder(context)
                                    .data(imageUrl)
                                    .crossfade(true)
                                    .build(),
                                contentDescription = currentAlbumData.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)),
                                error = painterResource(android.R.drawable.ic_menu_report_image),
                                placeholder = painterResource(android.R.drawable.ic_menu_gallery)
                            )

                            // PARTE 5: DEBUG VISUAL
                            Column(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .background(Color.Black.copy(alpha = 0.5f))
                            ) {
                                Text(text = "DEBUG INFO:", color = Color.Yellow, style = MaterialTheme.typography.labelSmall)
                                Text(text = "Title: ${currentAlbumData.title}", color = Color.White, style = MaterialTheme.typography.labelSmall)
                                Text(text = "Artist: ${currentAlbumData.artist}", color = Color.White, style = MaterialTheme.typography.labelSmall)
                                Text(text = "Img: ${currentAlbumData.image}", color = Color.White, style = MaterialTheme.typography.labelSmall)
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                PurpleDark.copy(alpha = 0.3f),
                                                PurplePrimary.copy(alpha = 0.7f),
                                                DarkBackground.copy(alpha = 0.9f)
                                            )
                                        )
                                    )
                            )

                            IconButton(
                                onClick = onBackClick,
                                modifier = Modifier
                                    .padding(top = 40.dp, start = 16.dp)
                                    .size(40.dp)
                                    .background(Color.Black.copy(alpha = 0.4f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back",
                                    tint = Color.White
                                )
                            }

                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(24.dp)
                            ) {
                                Text(
                                    text = currentAlbumData.title,
                                    style = MaterialTheme.typography.displayMedium,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = currentAlbumData.artist,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = PurpleLight
                                )
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = onPlayPauseClick,
                                modifier = Modifier.weight(1f).height(50.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary)
                            ) {
                                Icon(Icons.Filled.PlayArrow, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Play", fontWeight = FontWeight.Bold)
                            }

                            OutlinedButton(
                                onClick = { },
                                modifier = Modifier.weight(1f).height(50.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = PurpleLight)
                            ) {
                                Icon(Icons.Filled.Shuffle, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Shuffle", fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = CardWhite)
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Text("About this album", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(12.dp))
                                Text(currentAlbumData.description, color = TextSecondary)
                            }
                        }
                    }

                    item {
                        Spacer(Modifier.height(24.dp))
                        Text(
                            "Canciones (${tracks.size})",
                            modifier = Modifier.padding(horizontal = 24.dp),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }

                    itemsIndexed(tracks) { index, track ->
                        TrackItem(
                            trackNumber = index + 1,
                            trackName = track.title,
                            artist = track.artist,
                            imageUrl = imageUrl,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        MiniPlayer(
            album = album,
            isPlaying = isPlaying,
            onPlayPauseClick = onPlayPauseClick,
            onPlayerClick = { },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
