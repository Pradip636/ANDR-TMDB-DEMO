package com.tmdbdemo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tmdbdemo.app.data.model.MovieDetailResponse
import com.tmdbdemo.app.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieDetailViewModel(
    private val movieId: Int
) : ViewModel() {

    private val repository = MovieRepository()

    private val _movie = MutableStateFlow<MovieDetailResponse?>(null)
    val movie: StateFlow<MovieDetailResponse?> = _movie

    init {
        loadDetails()
    }

    private fun loadDetails() {
        viewModelScope.launch {
            _movie.value = repository.getMovieDetails(movieId)
        }
    }
}
