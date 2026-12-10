package com.movieRater.app.domain.usecase

import com.movieRater.app.domain.model.FavoriteMovie
import com.movieRater.app.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FavoriteUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    fun getFavorites(): Flow<List<FavoriteMovie>> = repository.getFavorites()
    fun isFavorite(movieId: Int): Flow<Boolean> = repository.isFavorite(movieId)
    suspend fun toggleFavorite(movie: FavoriteMovie, isFavorite: Boolean) {
        if (isFavorite) repository.removeFavorite(movie.movieId)
        else repository.addFavorite(movie)
    }
}
