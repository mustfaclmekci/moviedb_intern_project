package com.example.movies.ui.detail

import com.example.movies.domain.model.Movie

data class MovieDetailUiState(
    val isLoading: Boolean = true,
    val movie: Movie? = null,
    val error: String? = null
)
