package com.movieRater.app.presentation.ui.review

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.movieRater.app.domain.model.Review
import com.movieRater.app.domain.usecase.ReviewUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MyReviewsUiState(
    val reviews: List<Review> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class MyReviewsViewModel @Inject constructor(
    private val reviewUseCase: ReviewUseCase
) : ViewModel() {

    val uiState: StateFlow<MyReviewsUiState> = reviewUseCase.getAllReviews()
        .map { MyReviewsUiState(reviews = it, isLoading = false) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = MyReviewsUiState()
        )

    fun deleteReview(movieId: Int) {
        viewModelScope.launch { reviewUseCase.deleteReview(movieId) }
    }
}
