// app/src/main/java/com/example/movies/ui/detail/MovieDetailViewModel.kt
package com.example.movies.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movies.domain.usecase.GetMovieDetailsUseCase
import com.example.movies.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val getMovieDetails: GetMovieDetailsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MovieDetailUiState())
    val state = _state.asStateFlow()

    // Composable'dan gelen id ile çağıracağız
    fun load(id: Int) {
        viewModelScope.launch {
            getMovieDetails(id).collect { res ->
                when (res) {
                    is Resource.Loading -> _state.update { it.copy(isLoading = true, error = null) }
                    is Resource.Success -> _state.update { it.copy(isLoading = false, movie = res.data, error = null) }
                    is Resource.Error   -> _state.update { it.copy(isLoading = false, error = res.message) }
                }
            }
        }
    }
}
