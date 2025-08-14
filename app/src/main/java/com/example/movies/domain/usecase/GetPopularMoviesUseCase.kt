package com.example.movies.domain.usecase

import com.example.movies.domain.model.Movie
import com.example.movies.domain.repository.MovieRepository
import com.example.movies.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
//detailusecase ile aynı işlev
class GetPopularMoviesUseCase(
    private val repo: MovieRepository
) {
    operator fun invoke(page: Int = 1): Flow<Resource<List<Movie>>> = flow {
        emit(Resource.Loading)
        try {
            emit(Resource.Success(repo.getPopular(page)))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Bir şeyler ters gitti"))
        }
    }
}
