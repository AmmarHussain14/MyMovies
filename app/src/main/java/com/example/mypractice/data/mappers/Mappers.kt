package com.example.mypractice.data.mappers

import com.example.mypractice.data.local.entities.MovieEntity
import com.example.mypractice.data.remote.dto.MovieDetailsDto
import com.example.mypractice.data.remote.dto.MovieDto
import com.example.mypractice.model.Movie

fun MovieDto.toEntity(): MovieEntity = MovieEntity(
    id = id,
    title = title ?: "Untitled",
    overview = overview,
    posterPath = posterPath,
    releaseDate = releaseDate
)

fun MovieEntity.toDomain(): Movie = Movie(
    id = id,
    title = title,
    overview = overview,
    posterPath = posterPath,
    releaseDate = releaseDate,
    isBookmarked = isBookmarked
)

fun MovieDetailsDto.toDomain(): Movie = Movie(
    id = id,
    title = title ?: "Untitled",
    overview = overview,
    posterPath = posterPath,
    releaseDate = releaseDate,
    isBookmarked = false
)

fun Movie.toEntity(): MovieEntity = MovieEntity(
    id = this.id,
    title = this.title,
    overview = this.overview,
    posterPath = this.posterPath,
    releaseDate = this.releaseDate,
    isBookmarked = this.isBookmarked,
    lastUpdated = System.currentTimeMillis()
)