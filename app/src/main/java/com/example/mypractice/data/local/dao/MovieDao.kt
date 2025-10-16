package com.example.mypractice.data.local.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.mypractice.data.local.entities.MovieEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao {

    @Query("SELECT * FROM movies WHERE id = :id LIMIT 1")
    suspend fun getByIdOnce(id: Int): MovieEntity?

    @Query("SELECT * FROM movies WHERE id = :id LIMIT 1")
    fun getById(id: Int): Flow<MovieEntity?>

    @Query("SELECT * FROM movies ORDER BY lastUpdated DESC")
    fun getAllFlow(): Flow<List<MovieEntity>>

    @Query("SELECT * FROM movies WHERE isBookmarked = 1 ORDER BY title")
    fun getBookmarked(): Flow<List<MovieEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: MovieEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(movies: List<MovieEntity>)

    @Update
    suspend fun update(movie: MovieEntity)

    @Query("UPDATE movies SET isBookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmarked(id: Int, bookmarked: Boolean)

    @Query("DELETE FROM movies WHERE id = :id")
    suspend fun delete(id: Int)
}