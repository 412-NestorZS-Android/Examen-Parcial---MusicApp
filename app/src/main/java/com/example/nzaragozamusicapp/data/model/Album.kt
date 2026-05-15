package com.example.nzaragozamusicapp.data.model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

/**
 * Data model representing a music album from the API.
 * Uses SerializedName for Gson compatibility and @Serializable for Navigation.
 */
@Serializable
data class Album(
    @SerializedName("id")
    val id: String,
    @SerializedName("title")
    val title: String,
    @SerializedName("artist")
    val artist: String,
    @SerializedName("image")
    val image: String?,
    @SerializedName("description")
    val description: String
) {
    /**
     * Devuelve la URL completa de la imagen del álbum.
     * Maneja casos donde la URL es nula, vacía, absoluta o relativa.
     */
    val fullImageUrl: String
        get() {
            if (image.isNullOrBlank()) return ""
            if (image.startsWith("http")) return image
            
            val baseUrl = "https://musicapi.pjasoft.com"
            val sanitizedPath = if (image.startsWith("/")) image else "/$image"
            return "$baseUrl$sanitizedPath"
        }
}
