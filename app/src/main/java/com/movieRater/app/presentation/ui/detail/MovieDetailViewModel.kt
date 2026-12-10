package com.movieRater.app.presentation.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.movieRater.app.domain.model.*
import com.movieRater.app.domain.usecase.FavoriteUseCase
import com.movieRater.app.domain.usecase.GetMovieDetailUseCase
import com.movieRater.app.domain.usecase.ReviewUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MovieDetailUiState(
    val movieDetail: MovieDetail? = null,
    val cast: List<Cast> = emptyList(),
    val videos: List<Video> = emptyList(),
    val similarMovies: List<Movie> = emptyList(),
    val isFavorite: Boolean = false,
    val userReview: Review? = null,
    val isLoading: Boolean = true,
    val error: String? = null,
    val showReviewDialog: Boolean = false
)

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val getMovieDetailUseCase: GetMovieDetailUseCase,
    private val favoriteUseCase: FavoriteUseCase,
    private val reviewUseCase: ReviewUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MovieDetailUiState())
    val uiState: StateFlow<MovieDetailUiState> = _uiState.asStateFlow()

    private var currentMovieId: Int = -1

    fun loadMovie(movieId: Int) {
        if (currentMovieId == movieId) return
        currentMovieId = movieId

        // Observe favorite state
        favoriteUseCase.isFavorite(movieId)
            .onEach { isFav -> _uiState.update { it.copy(isFavorite = isFav) } }
            .launchIn(viewModelScope)

        // Observe user review
        reviewUseCase.getReviewForMovie(movieId)
            .onEach { review -> _uiState.update { it.copy(userReview = review) } }
            .launchIn(viewModelScope)

        // Fetch remote data
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            // Detail
            getMovieDetailUseCase.getDetail(movieId)
                .onSuccess { detail -> _uiState.update { it.copy(movieDetail = detail, isLoading = false) } }
                .onFailure { e -> _uiState.update { it.copy(error = e.message, isLoading = false) } }

            // Cast
            getMovieDetailUseCase.getCredits(movieId)
                .onSuccess { cast -> _uiState.update { it.copy(cast = cast) } }

            // Videos
            getMovieDetailUseCase.getVideos(movieId)
                .onSuccess { videos -> _uiState.update { it.copy(videos = videos) } }

            // Similar
            getMovieDetailUseCase.getSimilar(movieId)
                .onSuccess { similar -> _uiState.update { it.copy(similarMovies = similar.take(10)) } }
        }
    }

    fun toggleFavorite() {
        val detail = _uiState.value.movieDetail ?: return
        val isFav = _uiState.value.isFavorite
        viewModelScope.launch {
            favoriteUseCase.toggleFavorite(
                movie = FavoriteMovie(
                    movieId = detail.id,
                    title = detail.title,
                    posterPath = detail.posterPath,
                    backdropPath = detail.backdropPath,
                    voteAverage = detail.voteAverage,
                    releaseDate = detail.releaseDate,
                    overview = detail.overview,
                    addedAt = System.currentTimeMillis()
                ),
                isFavorite = isFav
            )
        }
    }

    fun showReviewDialog() { _uiState.update { it.copy(showReviewDialog = true) } }
    fun hideReviewDialog() { _uiState.update { it.copy(showReviewDialog = false) } }

    fun saveReview(rating: Float, text: String) {
        val detail = _uiState.value.movieDetail ?: return
        viewModelScope.launch {
            val existing = _uiState.value.userReview
            reviewUseCase.saveReview(
                Review(
                    id = existing?.id ?: 0L,
                    movieId = detail.id,
                    movieTitle = detail.title,
                    moviePosterPath = detail.posterPath,
                    rating = rating,
                    reviewText = text,
                    createdAt = existing?.createdAt ?: System.currentTimeMillis(),
                    updatedAt = System.currentTimeMillis()
                )
            )
            hideReviewDialog()
        }
    }

    fun deleteReview() {
        viewModelScope.launch { reviewUseCase.deleteReview(currentMovieId) }
    }
}
