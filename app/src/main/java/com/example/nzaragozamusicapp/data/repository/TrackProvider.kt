package com.example.nzaragozamusicapp.data.repository

import android.util.Log
import com.example.nzaragozamusicapp.data.model.Track

/**
 * Provides hardcoded real track lists per artist.
 * Falls back to a generic list if the artist is not recognized.
 */
object TrackProvider {

    fun getTracksByArtist(artist: String): List<Track> {
        val name = artist.trim().lowercase()

        Log.d("TRACK_DEBUG", "Artist recibido: $name")

        return when {
            name.contains("queen") -> listOf(
                Track("Bohemian Rhapsody", "Queen"),
                Track("Love of My Life", "Queen"),
                Track("You're My Best Friend", "Queen"),
                Track("Death on Two Legs", "Queen"),
                Track("Lazing on a Sunday Afternoon", "Queen")
            )

            name.contains("slipknot") -> listOf(
                Track("People = Shit", "Slipknot"),
                Track("Disasterpiece", "Slipknot"),
                Track("My Plague", "Slipknot"),
                Track("Left Behind", "Slipknot"),
                Track("The Heretic Anthem", "Slipknot")
            )

            name.contains("michael jackson") -> listOf(
                Track("Thriller", "Michael Jackson"),
                Track("Billie Jean", "Michael Jackson"),
                Track("Beat It", "Michael Jackson"),
                Track("Human Nature", "Michael Jackson"),
                Track("Wanna Be Startin' Somethin'", "Michael Jackson")
            )

            name.contains("vivaldi") -> listOf(
                Track("Spring", "Vivaldi"),
                Track("Summer", "Vivaldi"),
                Track("Autumn", "Vivaldi"),
                Track("Winter", "Vivaldi")
            )

            name.contains("rachmaninoff") -> listOf(
                Track("Moderato", "Rachmaninoff"),
                Track("Adagio sostenuto", "Rachmaninoff"),
                Track("Allegro scherzando", "Rachmaninoff")
            )

            name.contains("cristian castro") -> listOf(
                Track("Azul", "Cristian Castro"),
                Track("Lloviendo Estrellas", "Cristian Castro"),
                Track("Por Amarte Así", "Cristian Castro"),
                Track("Volver a Amar", "Cristian Castro")
            )

            name.contains("sin bandera") -> listOf(
                Track("Entra en mi vida", "Sin Bandera"),
                Track("Kilómetros", "Sin Bandera"),
                Track("Sirena", "Sin Bandera"),
                Track("Que lloro", "Sin Bandera")
            )

            else -> listOf(
                Track("Unknown Track", artist)
            )
        }
    }
}
