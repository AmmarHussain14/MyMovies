package com.example.mypractice.di

import com.example.mypractice.data.local.dao.MovieDao
import com.example.mypractice.data.remote.TmdbApi
import com.example.mypractice.repository.MovieRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideMovieRepository(api: TmdbApi, dao: MovieDao): MovieRepository =
        MovieRepository(api, dao)
}