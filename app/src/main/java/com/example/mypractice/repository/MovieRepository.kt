package com.example.mypractice.repository

import com.example.mypractice.data.local.dao.MovieDao
import com.example.mypractice.data.local.entities.MovieEntity
import com.example.mypractice.data.mappers.toDomain
import com.example.mypractice.data.mappers.toEntity
import com.example.mypractice.data.remote.TmdbApi
import com.example.mypractice.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MovieRepository @Inject constructor(
    private val api: TmdbApi,
    private val dao: MovieDao
) {

    // Expose cached list → and refresh network in background
    fun observeNowPlaying(): Flow<List<Movie>> = dao.getAllFlow()
        .flowOn(Dispatchers.IO)
        .mapEntitiesToDomain()

    fun observeBookmarked(): Flow<List<Movie>> = dao.getBookmarked()
        .flowOn(Dispatchers.IO)
        .mapEntitiesToDomain()

    // Helper to map Flow<List<MovieEntity>> -> Flow<List<Movie>>
    private fun Flow<List<MovieEntity>>.mapEntitiesToDomain(): Flow<List<Movie>> =
        map { list -> list.map { it.toDomain() } }

    // Fetch from network and store into DB (for now-playing)
    suspend fun refreshNowPlaying() {
        val resp = api.getNowPlaying()
        val entities = resp.results.map { it.toEntity() }
        dao.insertAll(entities)
    }

    suspend fun refreshTrending() {
        val resp = api.getTrendingMovies()
        val entities = resp.results.map { it.toEntity() }
        dao.insertAll(entities)
    }

    suspend fun searchMovies(query: String): List<Movie> {
        val resp = api.searchMovies(query)
        // we return domain models, not caching search to DB for simplicity
        return resp.results.map { Movie(
            id = it.id,
            title = it.title ?: "Untitled",
            overview = it.overview,
            posterPath = it.posterPath,
            releaseDate = it.releaseDate
        ) }
    }

    // get details: try DB first, else network
    suspend fun getMovieDetails(id: Int): Movie {
        val cached = dao.getByIdOnce(id)
        if (cached != null) return cached.toDomain()
        val dto = api.getMovieDetails(id)
        val domain = dto.toDomain()
        dao.insert(domain.toEntity().copy(isBookmarked = false))
        return domain
    }

    suspend fun setBookmarked(id: Int, bookmarked: Boolean) {
        dao.setBookmarked(id, bookmarked)
    }
}