package com.example.movies.data.network.dto

import com.squareup.moshi.Json

data class MovieDto(
    val id: Int,
    @Json(name = "title") val title: String?,
    @Json(name = "name") val name: String?,
    val overview: String?,
    @Json(name = "poster_path") val posterPath: String?,
    @Json(name = "backdrop_path") val backdropPath: String?,
    @Json(name = "vote_average") val voteAverage: Double?,
    @Json(name = "release_date") val releaseDate: String?
)
