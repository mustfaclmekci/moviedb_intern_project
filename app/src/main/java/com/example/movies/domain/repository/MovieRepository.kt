package com.example.movies.domain.repository

import com.example.movies.domain.model.Movie
// domain katmanındaki repository sözleşmesi

interface MovieRepository {
    suspend fun getPopular(page: Int = 1): List<Movie>
    suspend fun getMovie(id: Int): Movie
}
