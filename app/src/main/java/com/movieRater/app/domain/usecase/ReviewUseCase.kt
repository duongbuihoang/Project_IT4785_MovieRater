package com.movieRater.app.domain.usecase

import com.movieRater.app.domain.model.Review
import com.movieRater.app.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ReviewUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    fun getAllReviews(): Flow<List<Review>> = repository.getAllReviews()
    fun getReviewForMovie(movieId: Int): Flow<Review?> = repository.getReviewForMovie(movieId)
    suspend fun saveReview(review: Review) = repository.saveReview(review)
    suspend fun deleteReview(movieId: Int) = repository.deleteReview(movieId)
}
