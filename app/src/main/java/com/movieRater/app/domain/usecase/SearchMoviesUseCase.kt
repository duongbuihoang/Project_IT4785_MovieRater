package com.movieRater.app.domain.usecase

import com.movieRater.app.domain.model.Movie
import com.movieRater.app.domain.repository.MovieRepository
import javax.inject.Inject

class SearchMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(query: String, page: Int = 1): Result<List<Movie>> {
        if (query.isBlank()) return Result.success(emptyList())
        return repository.searchMovies(query, page)
    }
}
