package com.movieRater.app.domain.usecase

import com.movieRater.app.domain.model.Cast
import com.movieRater.app.domain.model.MovieDetail
import com.movieRater.app.domain.model.Video
import com.movieRater.app.domain.repository.MovieRepository
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend fun getDetail(movieId: Int): Result<MovieDetail> = repository.getMovieDetail(movieId)
    suspend fun getCredits(movieId: Int): Result<List<Cast>> = repository.getMovieCredits(movieId)
    suspend fun getVideos(movieId: Int): Result<List<Video>> = repository.getMovieVideos(movieId)
    suspend fun getSimilar(movieId: Int): Result<List<com.movieRater.app.domain.model.Movie>> = repository.getSimilarMovies(movieId)
}
