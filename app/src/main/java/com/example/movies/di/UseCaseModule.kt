package com.example.movies.di

import com.example.movies.domain.repository.MovieRepository
import com.example.movies.domain.usecase.GetMovieDetailsUseCase
import com.example.movies.domain.usecase.GetPopularMoviesUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

//bu dosya UseCase’leri Hilt ile üretip enjekte eden modül. Yani “MovieRepository hazırsa, ondan GetPopularMoviesUseCase ve GetMovieDetailsUseCase örneklerini oluştur, tekil (singleton) olarak uygulama geneline ver
@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetPopularMoviesUseCase(
        repo: MovieRepository
    ): GetPopularMoviesUseCase = GetPopularMoviesUseCase(repo)

    @Provides
    @Singleton
    fun provideGetMovieDetailsUseCase(
        repo: MovieRepository
    ): GetMovieDetailsUseCase = GetMovieDetailsUseCase(repo)
}
