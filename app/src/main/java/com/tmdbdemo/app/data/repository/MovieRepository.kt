package com.tmdbdemo.app.data.repository
import com.tmdbdemo.app.BuildConfig
import com.tmdbdemo.app.data.model.MovieDetailResponse
import com.tmdbdemo.app.data.remote.NetworkModule

class MovieRepository {

    suspend fun getPopularMovies(page: Int) =
        NetworkModule.api.getPopularMovies(
            apiKey = BuildConfig.TMDB_API_KEY,
            page = page
        )

    suspend fun getMovieDetails(movieId: Int): MovieDetailResponse {
        return NetworkModule.api.getMovieDetails(
            movieId = movieId,
            apiKey = BuildConfig.TMDB_API_KEY
        )
    }

}
