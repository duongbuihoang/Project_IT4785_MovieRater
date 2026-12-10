package com.movieRater.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.movieRater.app.data.local.dao.FavoriteMovieDao
import com.movieRater.app.data.local.dao.ReviewDao
import com.movieRater.app.data.local.entity.FavoriteMovieEntity
import com.movieRater.app.data.local.entity.ReviewEntity

@Database(
    entities = [FavoriteMovieEntity::class, ReviewEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MovieRaterDatabase : RoomDatabase() {
    abstract fun favoriteMovieDao(): FavoriteMovieDao
    abstract fun reviewDao(): ReviewDao
}
