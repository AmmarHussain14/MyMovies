package com.example.mypractice.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val overview: String?,
    val posterPath: String?,
    val releaseDate: String?,
    val isBookmarked: Boolean = false,
    val lastUpdated: Long = System.currentTimeMillis()
)