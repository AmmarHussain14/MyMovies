package com.example.mypractice.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.mypractice.data.local.dao.MovieDao
import com.example.mypractice.data.local.entities.MovieEntity

@Database(entities = [MovieEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao
}