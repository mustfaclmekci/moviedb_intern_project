package com.example.movies.domain.usecase

import com.example.movies.domain.model.Movie
import com.example.movies.domain.repository.MovieRepository
import com.example.movies.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
// bu dosya usecase filmi id ile getir yükleniyor / hata mesajı döndürüyor.
class GetMovieDetailsUseCase(
    private val repo: MovieRepository
) {
    operator fun invoke(id: Int): Flow<Resource<Movie>> = flow {
        emit(Resource.Loading) //flow=  UI’ye önce loading, sonra error veya success emit edebilmek için.
        try {
            emit(Resource.Success(repo.getMovie(id))) // success = başarılı
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Bir şeyler ters gitti")) // error
        }
    }
}
