package com.example.nzaragozamusicapp.ui.screens.detail

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nzaragozamusicapp.data.model.Album
import com.example.nzaragozamusicapp.data.repository.AlbumRepository
import kotlinx.coroutines.launch

class DetailViewModel : ViewModel() {
    private val repository = AlbumRepository()

    private val _album = mutableStateOf<Album?>(null)
    val album: State<Album?> = _album

    private val _isLoading = mutableStateOf(true)
    val isLoading: State<Boolean> = _isLoading

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    fun loadAlbum(albumId: String, onAlbumLoaded: (Album) -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            val result = repository.getAlbumById(albumId)
            result.onSuccess { fetchedAlbum ->
                _album.value = fetchedAlbum
                onAlbumLoaded(fetchedAlbum)
                _isLoading.value = false
            }.onFailure { error ->
                _errorMessage.value = error.message ?: "Error al cargar el álbum"
                _isLoading.value = false
            }
        }
    }
}
