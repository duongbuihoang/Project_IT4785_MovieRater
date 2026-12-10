package com.movieRater.app.domain.model

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val voteAverage: Double,
    val voteCount: Int,
    val releaseDate: String,
    val popularity: Double
)

data class MovieDetail(
    val id: Int,
    val title: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val voteAverage: Double,
    val voteCount: Int,
    val releaseDate: String,
    val runtime: Int?,
    val genres: List<String>,
    val countries: List<String>,
    val tagline: String?,
    val status: String?
)

data class Cast(
    val id: Int,
    val name: String,
    val character: String,
    val profilePath: String?,
    val order: Int
)

data class Video(
    val id: String,
    val key: String,
    val name: String,
    val site: String,
    val type: String
)

data class Genre(
    val id: Int,
    val name: String
)

data class Review(
    val id: Long,
    val movieId: Int,
    val movieTitle: String,
    val moviePosterPath: String?,
    val rating: Float,
    val reviewText: String,
    val createdAt: Long,
    val updatedAt: Long
)

data class FavoriteMovie(
    val movieId: Int,
    val title: String,
    val posterPath: String?,
    val backdropPath: String?,
    val voteAverage: Double,
    val releaseDate: String?,
    val overview: String?,
    val addedAt: Long
)

enum class MovieCategory {
    POPULAR, TOP_RATED, NOW_PLAYING, UPCOMING
}
