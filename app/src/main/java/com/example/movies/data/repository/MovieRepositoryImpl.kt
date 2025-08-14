package com.example.movies.data.repository

import com.example.movies.data.mapper.toDomain
import com.example.movies.data.network.TmdbApi
import com.example.movies.domain.model.Movie
import com.example.movies.domain.repository.MovieRepository
import javax.inject.Inject
//tdmbApi’den gelen ham veriyi alıp domain modeline çevirerek uygulamaya servis eden katman.
class MovieRepositoryImpl @Inject constructor(
    private val api: TmdbApi //ağ çağrısı
) : MovieRepository {
    override suspend fun getPopular(page: Int): List<Movie> =
        api.getPopular(page).results.map { it.toDomain() } // gelen çağrıyı domain modeline dönüştürür

    override suspend fun getMovie(id: Int): Movie =
        api.getMovieDetails(id).toDomain()
}
