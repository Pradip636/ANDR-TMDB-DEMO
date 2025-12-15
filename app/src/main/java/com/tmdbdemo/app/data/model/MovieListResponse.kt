package com.tmdbdemo.app.data.model

data class MovieListResponse(
    val page: Int,
    val results: List<Movie>
)