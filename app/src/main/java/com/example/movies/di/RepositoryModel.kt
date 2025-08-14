package com.example.movies.di

import com.example.movies.data.repository.MovieRepositoryImpl
import com.example.movies.domain.repository.MovieRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
//bu dosya Hilt bağımlılık bağlama (binding) modülü. Kısaca: “MovieRepository isteyen herkese MovieRepositoryImpl ver” diye Hilt’e kural koyuyorsun.
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindMovieRepository(
        impl: MovieRepositoryImpl
    ): MovieRepository
}
