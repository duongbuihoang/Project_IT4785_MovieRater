package com.movieRater.app.presentation.ui.watchlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.movieRater.app.domain.model.FavoriteMovie
import com.movieRater.app.domain.usecase.FavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WatchlistUiState(
    val favorites: List<FavoriteMovie> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class WatchlistViewModel @Inject constructor(
    private val favoriteUseCase: FavoriteUseCase
) : ViewModel() {

    val uiState: StateFlow<WatchlistUiState> = favoriteUseCase.getFavorites()
        .map { WatchlistUiState(favorites = it, isLoading = false) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = WatchlistUiState()
        )

    fun removeFavorite(movie: FavoriteMovie) {
        viewModelScope.launch {
            favoriteUseCase.toggleFavorite(movie, isFavorite = true)
        }
    }
}
