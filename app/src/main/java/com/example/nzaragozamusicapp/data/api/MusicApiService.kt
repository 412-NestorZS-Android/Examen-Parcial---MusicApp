package com.example.nzaragozamusicapp.data.api

import com.example.nzaragozamusicapp.data.model.Album
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Retrofit service interface for the Music API.
 * Updated to return Response wrapper for better logging and error handling.
 */
interface MusicApiService {

    @GET("api/albums")
    suspend fun getAlbums(): Response<List<Album>>

    @GET("api/albums/{id}")
    suspend fun getAlbumById(@Path("id") id: String): Response<Album>
}
