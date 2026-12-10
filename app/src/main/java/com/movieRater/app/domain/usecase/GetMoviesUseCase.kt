package com.movieRater.app.domain.usecase

import com.movieRater.app.domain.model.Movie
import com.movieRater.app.domain.model.MovieCategory
import com.movieRater.app.domain.repository.MovieRepository
import javax.inject.Inject

class GetMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(category: MovieCategory, page: Int = 1): Result<List<Movie>> {
        return when (category) {
            MovieCategory.POPULAR -> repository.getPopularMovies(page)
            MovieCategory.TOP_RATED -> repository.getTopRatedMovies(page)
            MovieCategory.NOW_PLAYING -> repository.getNowPlayingMovies(page)
            MovieCategory.UPCOMING -> repository.getUpcomingMovies(page)
        }
    }
}
