package com.tmdbdemo.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tmdbdemo.app.data.model.Movie
import com.tmdbdemo.app.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
class MovieViewModel : ViewModel() {

    private val repository = MovieRepository()

    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    private var currentPage = 1
    private var isLoading = false

    init {
        loadMoreMovies()
    }

    fun loadMoreMovies() {
        if (isLoading) return

        viewModelScope.launch {
            isLoading = true
            val response = repository.getPopularMovies(currentPage)
            _movies.value += response.results
            currentPage++
            isLoading = false
        }
    }
}
