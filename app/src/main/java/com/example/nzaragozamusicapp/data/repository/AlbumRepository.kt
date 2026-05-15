package com.example.nzaragozamusicapp.data.repository

import android.util.Log
import com.example.nzaragozamusicapp.data.api.RetrofitClient
import com.example.nzaragozamusicapp.data.model.Album

/**
 * Repository class abstracting data access from the Music API.
 */
class AlbumRepository {

    private val apiService = RetrofitClient.instance

    /**
     * Fetches all albums from the API.
     */
    suspend fun getAlbums(): Result<List<Album>> {
        return try {
            val response = apiService.getAlbums()
            
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Log.e("API_RESPONSE", "Network failure", e)
            Result.failure(e)
        }
    }

    /**
     * Fetches a single album by its ID.
     */
    suspend fun getAlbumById(id: String): Result<Album> {
        return try {
            val response = apiService.getAlbumById(id)

            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Log.e("API_RESPONSE", "Network failure", e)
            Result.failure(e)
        }
    }
}
