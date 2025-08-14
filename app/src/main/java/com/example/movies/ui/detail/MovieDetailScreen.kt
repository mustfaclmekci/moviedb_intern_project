@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.movies.ui.detail

import android.annotation.SuppressLint
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.HorizontalDivider

// Hilt ile viewmodeli alıyor, LaunchedEffect ile vm.load(movieId) tetikliyor, state’i toplayıp load error succes üçlemesini UI’da çiziyor.
@SuppressLint("DefaultLocale")
@Composable
fun MovieDetailScreen(
    movieId: Int,
    onBack: () -> Unit,
    vm: MovieDetailViewModel = hiltViewModel()
) {
    // movieId geldikçe detay yükle (VM'de load(id) fonksiyonu olmalı)
    LaunchedEffect(movieId) {
        vm.load(movieId)
    }

    val state by vm.state.collectAsState() //state değiştikçe ui güncelleniyor (collectAsState)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.movie?.title ?: "Detay") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Geri")
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when {
                state.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                state.error != null -> Text(state.error!!, Modifier.align(Alignment.Center))
                else -> {
                    val m = state.movie!!
                    Column(
                        Modifier.fillMaxSize().padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AsyncImage(
                            model = m.backdropUrl ?: m.posterUrl,
                            contentDescription = m.title,
                            modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                        )
                        Text(m.title, style = MaterialTheme.typography.headlineSmall)
                        Text("Puan: ${String.format("%.1f", m.voteAverage)}")
                        if (!m.releaseDate.isNullOrBlank()) Text("Tarih: ${m.releaseDate}")
                        Divider()
                        Text(m.overview.ifBlank { "Açıklama bulunamadı." })
                    }
                }
            }
        }
    }
}
