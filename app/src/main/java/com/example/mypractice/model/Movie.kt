package com.example.mypractice.model

data class Movie(
    val id: Int,
    val title: String,
    val overview: String?,
    val posterPath: String?,
    val releaseDate: String?,
    val isBookmarked: Boolean = false
) {
    fun posterFullUrl(): String? {
        // TMDB image base
        return posterPath?.let { "https://image.tmdb.org/t/p/w500$it" }
    }
}
