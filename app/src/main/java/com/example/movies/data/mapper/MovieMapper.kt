package com.example.movies.data.mapper

import com.example.movies.data.network.dto.MovieDto   // <-- ÖNEMLİ
import com.example.movies.domain.model.Movie
//url ve resimleri istediğin size'a göre ayarlama
private const val IMAGE_BASE = "https://image.tmdb.org/t/p/"
private const val POSTER_SIZE = "w342"
private const val BACKDROP_SIZE = "w780"

private fun String?.posterUrl() = this?.let { "$IMAGE_BASE$POSTER_SIZE$it" }
private fun String?.backdropUrl() = this?.let { "$IMAGE_BASE$BACKDROP_SIZE$it" }
//mapping işlemi
fun MovieDto.toDomain() = Movie(
    id = id,
    title = (title ?: name).orEmpty(),
    overview = overview.orEmpty(),
    posterUrl = posterPath.posterUrl(),
    backdropUrl = backdropPath.backdropUrl(),
    voteAverage = voteAverage ?: 0.0,
    releaseDate = releaseDate
)
