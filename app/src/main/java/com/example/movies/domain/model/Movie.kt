package com.example.movies.domain.model


data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val posterUrl: String?,   // w342
    val backdropUrl: String?, // w780
    val voteAverage: Double,
    val releaseDate: String?
)
