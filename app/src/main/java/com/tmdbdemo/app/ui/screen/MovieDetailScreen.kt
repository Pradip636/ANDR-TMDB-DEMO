package com.tmdbdemo.app.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.tmdbdemo.app.data.model.MovieDetailResponse
import com.tmdbdemo.app.ui.viewmodel.MovieDetailViewModel
import com.tmdbdemo.app.ui.viewmodel.MovieDetailViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailScreen(movieId: Int) {

    val viewModel: MovieDetailViewModel = viewModel(
        factory = MovieDetailViewModelFactory(movieId)
    )

    val movie by viewModel.movie.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(movie?.title ?: "Movie Details") }
            )
        }
    ) { padding ->

        if (movie == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            MovieDetailContent(
                movie = movie!!,
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
fun MovieDetailContent(
    movie: MovieDetailResponse,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
    ) {

        // 🎬 Backdrop
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w780${movie.backdropPath}",
            contentDescription = movie.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        )

        Spacer(Modifier.height(16.dp))

        // 🎞 Poster + Title
        Row(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w342${movie.posterPath}",
                contentDescription = movie.title,
                modifier = Modifier
                    .width(120.dp)
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.width(16.dp))

            Column {
                Text(
                    movie.title,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(Modifier.height(6.dp))

                if (movie.tagline.isNotBlank()) {
                    Text(
                        text = "“${movie.tagline}”",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(Modifier.height(8.dp))

                Text("⭐ ${movie.rating}")
                movie.runtime?.let {
                    Text("⏱ $it min")
                }
                Text("📅 ${movie.releaseDate}")
            }
        }

        Spacer(Modifier.height(16.dp))

        // 🎭 Genres
        FlowRow(
            modifier = Modifier.padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            movie.genres.forEach { genre ->
                AssistChip(
                    onClick = {},
                    label = { Text(genre.name) }
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // 📝 Overview
        Text(
            text = "Overview",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = movie.overview,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(Modifier.height(24.dp))
    }
}
