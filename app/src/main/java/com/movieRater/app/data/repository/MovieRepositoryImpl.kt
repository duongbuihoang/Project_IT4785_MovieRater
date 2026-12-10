package com.movieRater.app.data.repository

import com.movieRater.app.data.local.dao.FavoriteMovieDao
import com.movieRater.app.data.local.dao.ReviewDao
import com.movieRater.app.data.local.entity.FavoriteMovieEntity
import com.movieRater.app.data.local.entity.ReviewEntity
import com.movieRater.app.data.remote.api.TmdbApiService
import com.movieRater.app.domain.model.*
import com.movieRater.app.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MovieRepositoryImpl @Inject constructor(
    private val apiService: TmdbApiService,
    private val favoriteMovieDao: FavoriteMovieDao,
    private val reviewDao: ReviewDao
) : MovieRepository {

    // ── Remote ──────────────────────────────────────────────────────────────

    override suspend fun getPopularMovies(page: Int): Result<List<Movie>> = runCatching {
        apiService.getPopularMovies(page).results.map { it.toDomain() }
    }

    override suspend fun getTopRatedMovies(page: Int): Result<List<Movie>> = runCatching {
        apiService.getTopRatedMovies(page).results.map { it.toDomain() }
    }

    override suspend fun getNowPlayingMovies(page: Int): Result<List<Movie>> = runCatching {
        apiService.getNowPlayingMovies(page).results.map { it.toDomain() }
    }

    override suspend fun getUpcomingMovies(page: Int): Result<List<Movie>> = runCatching {
        apiService.getUpcomingMovies(page).results.map { it.toDomain() }
    }

    override suspend fun getMovieDetail(movieId: Int): Result<MovieDetail> = runCatching {
        apiService.getMovieDetail(movieId).let { dto ->
            MovieDetail(
                id = dto.id,
                title = dto.title,
                overview = dto.overview ?: "",
                posterPath = dto.posterPath,
                backdropPath = dto.backdropPath,
                voteAverage = dto.voteAverage,
                voteCount = dto.voteCount,
                releaseDate = dto.releaseDate ?: "",
                runtime = dto.runtime,
                genres = dto.genres?.map { it.name } ?: emptyList(),
                countries = dto.productionCountries?.map { it.name } ?: emptyList(),
                tagline = dto.tagline,
                status = dto.status
            )
        }
    }

    override suspend fun getMovieCredits(movieId: Int): Result<List<Cast>> = runCatching {
        apiService.getMovieCredits(movieId).cast.map { dto ->
            Cast(
                id = dto.id,
                name = dto.name,
                character = dto.character ?: "",
                profilePath = dto.profilePath,
                order = dto.order
            )
        }.sortedBy { it.order }.take(20)
    }

    override suspend fun getMovieVideos(movieId: Int): Result<List<Video>> = runCatching {
        apiService.getMovieVideos(movieId).results.map { dto ->
            Video(
                id = dto.id,
                key = dto.key,
                name = dto.name,
                site = dto.site,
                type = dto.type
            )
        }
    }

    override suspend fun getSimilarMovies(movieId: Int): Result<List<Movie>> = runCatching {
        apiService.getSimilarMovies(movieId).results.map { it.toDomain() }
    }

    override suspend fun searchMovies(query: String, page: Int): Result<List<Movie>> = runCatching {
        apiService.searchMovies(query, page).results.map { it.toDomain() }
    }

    override suspend fun getGenres(): Result<List<Genre>> = runCatching {
        apiService.getGenreList().genres.map { Genre(it.id, it.name) }
    }

    // ── Local Favorites ──────────────────────────────────────────────────────

    override fun getFavorites(): Flow<List<FavoriteMovie>> =
        favoriteMovieDao.getAllFavorites().map { entities ->
            entities.map { it.toDomain() }
        }

    override fun isFavorite(movieId: Int): Flow<Boolean> =
        favoriteMovieDao.isFavorite(movieId)

    override suspend fun addFavorite(movie: FavoriteMovie) {
        favoriteMovieDao.insertFavorite(movie.toEntity())
    }

    override suspend fun removeFavorite(movieId: Int) {
        favoriteMovieDao.deleteFavoriteById(movieId)
    }

    // ── Local Reviews ────────────────────────────────────────────────────────

    override fun getAllReviews(): Flow<List<Review>> =
        reviewDao.getAllReviews().map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getReviewForMovie(movieId: Int): Flow<Review?> =
        reviewDao.getReviewForMovie(movieId).map { it?.toDomain() }

    override suspend fun saveReview(review: Review) {
        reviewDao.insertReview(review.toEntity())
    }

    override suspend fun deleteReview(movieId: Int) {
        reviewDao.deleteReviewByMovieId(movieId)
    }

    // ── Mappers ──────────────────────────────────────────────────────────────

    private fun com.movieRater.app.data.remote.dto.MovieDto.toDomain() = Movie(
        id = id,
        title = title,
        overview = overview ?: "",
        posterPath = posterPath,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        voteCount = voteCount,
        releaseDate = releaseDate ?: "",
        popularity = popularity
    )

    private fun FavoriteMovieEntity.toDomain() = FavoriteMovie(
        movieId = movieId,
        title = title,
        posterPath = posterPath,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        releaseDate = releaseDate,
        overview = overview,
        addedAt = addedAt
    )

    private fun FavoriteMovie.toEntity() = FavoriteMovieEntity(
        movieId = movieId,
        title = title,
        posterPath = posterPath,
        backdropPath = backdropPath,
        voteAverage = voteAverage,
        releaseDate = releaseDate,
        overview = overview,
        addedAt = addedAt
    )

    private fun ReviewEntity.toDomain() = Review(
        id = id,
        movieId = movieId,
        movieTitle = movieTitle,
        moviePosterPath = moviePosterPath,
        rating = rating,
        reviewText = reviewText,
        createdAt = createdAt,
        updatedAt = updatedAt
    )

    private fun Review.toEntity() = ReviewEntity(
        id = id,
        movieId = movieId,
        movieTitle = movieTitle,
        moviePosterPath = moviePosterPath,
        rating = rating,
        reviewText = reviewText,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
