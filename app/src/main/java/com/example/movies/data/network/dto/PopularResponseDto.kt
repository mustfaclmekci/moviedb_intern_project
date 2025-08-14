package com.example.movies.data.network.dto
// popüler filmler için dto
data class PopularResponseDto(
    val page: Int,
    val results: List<MovieDto>,
    val total_pages: Int
)
