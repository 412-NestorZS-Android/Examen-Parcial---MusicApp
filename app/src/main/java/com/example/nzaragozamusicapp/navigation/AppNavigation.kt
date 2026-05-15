package com.example.nzaragozamusicapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.nzaragozamusicapp.data.model.Album
import com.example.nzaragozamusicapp.ui.screens.detail.DetailScreen
import com.example.nzaragozamusicapp.ui.screens.home.HomeScreen

/**
 * Navigation route constants.
 */
object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{albumId}"

    fun detailRoute(albumId: String): String = "detail/$albumId"
}

/**
 * Main navigation graph composable.
 * Manages navigation between Home and Detail screens,
 * and maintains shared state for the mini player.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Shared mini-player state
    var currentAlbum by remember { mutableStateOf<Album?>(null) }
    var isPlaying by remember { mutableStateOf(false) }

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        // Home Screen
        composable(Routes.HOME) {
            HomeScreen(
                onAlbumClick = { album ->
                    navController.navigate(Routes.detailRoute(album.id))
                },
                currentAlbum = currentAlbum,
                isPlaying = isPlaying,
                onPlayPauseClick = { isPlaying = !isPlaying },
                onAlbumSelected = { album ->
                    currentAlbum = album
                }
            )
        }

        // Detail Screen
        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("albumId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val albumId = backStackEntry.arguments?.getString("albumId") ?: ""
            DetailScreen(
                albumId = albumId,
                onBackClick = { navController.popBackStack() },
                currentAlbum = currentAlbum,
                isPlaying = isPlaying,
                onPlayPauseClick = { isPlaying = !isPlaying },
                onAlbumSelected = { album ->
                    currentAlbum = album
                }
            )
        }
    }
}
