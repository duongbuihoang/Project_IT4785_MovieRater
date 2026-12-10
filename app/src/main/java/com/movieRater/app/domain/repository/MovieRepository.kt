package com.movieRater.app.domain.repository

import com.movieRater.app.domain.model.*
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    suspend fun getPopularMovies(page: Int): Result<List<Movie>>
    suspend fun getTopRatedMovies(page: Int): Result<List<Movie>>
    suspend fun getNowPlayingMovies(page: Int): Result<List<Movie>>
    suspend fun getUpcomingMovies(page: Int): Result<List<Movie>>
    suspend fun getMovieDetail(movieId: Int): Result<MovieDetail>
    suspend fun getMovieCredits(movieId: Int): Result<List<Cast>>
    suspend fun getMovieVideos(movieId: Int): Result<List<Video>>
    suspend fun getSimilarMovies(movieId: Int): Result<List<Movie>>
    suspend fun searchMovies(query: String, page: Int): Result<List<Movie>>
    suspend fun getGenres(): Result<List<Genre>>

    // Local favorites
    fun getFavorites(): Flow<List<FavoriteMovie>>
    fun isFavorite(movieId: Int): Flow<Boolean>
    suspend fun addFavorite(movie: FavoriteMovie)
    suspend fun removeFavorite(movieId: Int)

    // Local reviews
    fun getAllReviews(): Flow<List<Review>>
    fun getReviewForMovie(movieId: Int): Flow<Review?>
    suspend fun saveReview(review: Review)
    suspend fun deleteReview(movieId: Int)
}
