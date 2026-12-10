package com.movieRater.app.presentation.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.movieRater.app.domain.model.Movie
import com.movieRater.app.domain.model.MovieCategory
import com.movieRater.app.domain.usecase.GetMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val selectedCategory: MovieCategory = MovieCategory.POPULAR,
    val movies: List<Movie> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadMovies(MovieCategory.POPULAR)
    }

    fun selectCategory(category: MovieCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
        loadMovies(category)
    }

    fun loadMovies(category: MovieCategory = _uiState.value.selectedCategory) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            getMoviesUseCase(category)
                .onSuccess { movies ->
                    _uiState.update { it.copy(movies = movies, isLoading = false) }
                }
                .onFailure { e ->
                    _uiState.update { it.copy(error = e.message, isLoading = false) }
                }
        }
    }
}
