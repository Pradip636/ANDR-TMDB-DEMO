package com.tmdbdemo.app.data.model

import com.squareup.moshi.Json
data class MovieDetailResponse(
    val id: Int,
    val title: String,
    val overview: String,

    @Json(name = "poster_path")
    val posterPath: String?,

    @Json(name = "backdrop_path")
    val backdropPath: String?,

    @Json(name = "vote_average")
    val rating: Double,

    @Json(name = "release_date")
    val releaseDate: String,

    val runtime: Int?,
    val tagline: String,

    val genres: List<Genre>
)

data class Genre(
    val id: Int,
    val name: String
)
