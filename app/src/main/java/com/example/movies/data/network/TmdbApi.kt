//retrofit arayüzü

package com.example.movies.data.network

import com.example.movies.data.network.dto.MovieDto
import com.example.movies.data.network.dto.PopularResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
//endpoint işlemi bir apı de belirli veriye giden bir istektir
interface TmdbApi {
    @GET("movie/popular") //popüler filmler için endpoint
    suspend fun getPopular(
        @Query("page") page: Int = 1, //sayfa numarası
        @Query("language") language: String = "tr-TR"
    ): PopularResponseDto

    @GET("movie/{id}") // movie detay için endpoint
    suspend fun getMovieDetails(
        @Path("id") id: Int,
        @Query("language") language: String = "tr-TR"
    ): MovieDto
}
