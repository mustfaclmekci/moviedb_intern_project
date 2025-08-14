package com.example.movies.domain.usecase

import com.example.movies.domain.model.Movie
import com.example.movies.domain.repository.MovieRepository
import com.example.movies.util.Resource   // <-- burası önemli
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetMovieDetailsUseCase(
    private val repo: MovieRepository
) {
    operator fun invoke(id: Int): Flow<Resource<Movie>> = flow {
        emit(Resource.Loading)
        try {
            emit(Resource.Success(repo.getMovie(id)))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Bir şeyler ters gitti"))
        }
    }
}
