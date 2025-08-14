package com.example.movies.data.network

import com.example.movies.data.network.dto.MovieDto
import com.example.movies.data.network.dto.PopularResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApi {
    @GET("movie/popular")
    suspend fun getPopular(
        @Query("page") page: Int = 1,
        @Query("language") language: String = "tr-TR"
    ): PopularResponseDto

    @GET("movie/{id}")
    suspend fun getMovieDetails(
        @Path("id") id: Int,
        @Query("language") language: String = "tr-TR"
    ): MovieDto
}
