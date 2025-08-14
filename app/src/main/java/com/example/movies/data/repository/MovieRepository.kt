package com.example.movies.data.repository

import com.example.movies.domain.model.Movie
//DTOlar ham veridir ui için direkt uygun değildir  ui' ın doğrudan kullanacağı temiz domain modeli bu aşamada yapılıyor
interface MovieRepository {
    suspend fun getPopular(page: Int = 1): List<Movie>
    suspend fun getMovie(id: Int): Movie
}