package com.example.nzaragozamusicapp.ui.screens.home

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nzaragozamusicapp.data.model.Album
import com.example.nzaragozamusicapp.data.repository.AlbumRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val repository = AlbumRepository()

    private val _albumState = mutableStateOf<List<Album>>(emptyList())
    val albumState: State<List<Album>> = _albumState

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    fun loadAlbums() {
        Log.d("STATE", "Cargando datos...")
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            val result = repository.getAlbums()
            result.onSuccess { fetchedAlbums ->
                _albumState.value = fetchedAlbums
                _isLoading.value = false
            }.onFailure { error ->
                _errorMessage.value = error.message ?: "Error al cargar álbumes"
                _isLoading.value = false
            }
        }
    }
}
