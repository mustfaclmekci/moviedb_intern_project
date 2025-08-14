package com.example.movies.data.repository

import com.example.movies.domain.model.Movie

interface MovieRepository {
    suspend fun getPopular(page: Int = 1): List<Movie>
    suspend fun getMovie(id: Int): Movie
}