package com.example.movies.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.movies.ui.list.MovieListScreen
import com.example.movies.ui.detail.MovieDetailScreen

sealed class Screen(val route: String) {
    data object List : Screen("movies")
    data object Detail : Screen("movie/{id}") {
        const val ARG_ID = "id"
        fun createRoute(id: Int) = "movie/$id"
    }
}

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.List.route
    ) {
        composable(Screen.List.route) {
            MovieListScreen(
                onMovieClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument(Screen.Detail.ARG_ID) { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt(Screen.Detail.ARG_ID) ?: return@composable
            MovieDetailScreen(
                movieId = id, // <-- ÖNEMLİ
                onBack = { navController.popBackStack() }
            )
        }
    }
}
