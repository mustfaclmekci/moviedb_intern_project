@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.example.movies.ui.list

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.movies.domain.model.Movie
import com.example.movies.ui.components.PosterCard
import com.example.movies.ui.components.ShimmerBox

@Composable
fun MovieListScreen(
    onMovieClick: (Int) -> Unit,
    vm: MovieListViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Popüler Filmler") },
                actions = {
                    IconButton(onClick = { /* TODO: Search açılacaksa buraya */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Ara")
                    }
                    IconButton(onClick = vm::refresh) {
                        Icon(Icons.Filled.Refresh, contentDescription = "Yenile")
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {

            when {
                state.isLoading -> {
                    // Shimmer grid
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(140.dp),
                        contentPadding = PaddingValues(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(12) {
                            ShimmerBox(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(2f / 3f)
                            )
                        }
                    }
                }

                state.error != null -> {
                    ErrorSection(
                        message = state.error ?: "Bir şeyler ters gitti.",
                        onRetry = vm::refresh,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    AnimatedVisibility(
                        visible = state.movies.isNotEmpty(),
                        enter = fadeIn(animationSpec = tween(300))
                    ) {
                        MovieGrid(
                            movies = state.movies,
                            onMovieClick = onMovieClick
                        )
                    }

                    if (state.movies.isEmpty()) {
                        EmptySection(modifier = Modifier.align(Alignment.Center))
                    }
                }
            }
        }
    }
}

@Composable
private fun MovieGrid(
    movies: List<Movie>,
    onMovieClick: (Int) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(140.dp),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(movies, key = { it.id }) { movie ->
            PosterCard(
                movie = movie,
                modifier = Modifier.fillMaxWidth(),
                onClick = { onMovieClick(movie.id) }
            )
        }
    }
}

@Composable
private fun EmptySection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Gösterilecek film yok", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(6.dp))
        Text("Yenilemeyi deneyin.", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun ErrorSection(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(message, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Button(onClick = onRetry) { Text("Tekrar Dene") }
    }
}
