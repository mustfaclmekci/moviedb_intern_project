package com.example.movies.ui.detail

import com.example.movies.domain.model.Movie

data class MovieDetailUiState(
    val isLoading: Boolean = true, //veri durumunu kontrol ediyor
    val movie: Movie? = null,
    val error: String? = null
)
