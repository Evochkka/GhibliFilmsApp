package com.example.ghiblifilmsapp.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.ghiblifilmsapp.domain.model.Film
import com.example.ghiblifilmsapp.ui.viewmodel.FilmListViewModel

@Composable
fun FilmListScreen(
    navController: NavController,
    viewModel: FilmListViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        when {
            state.isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            state.errorMessage != null -> {
                ErrorMessage(
                    message = state.errorMessage!!,
                    onRetry = { viewModel.retry() }
                )
            }
            else -> {
                FilmListContent(
                    films = state.films,
                    onFilmClick = { filmId ->
                        navController.navigate("detail/$filmId")
                    }
                )
            }
        }
    }
}

@Composable
fun FilmListContent(films: List<Film>, onFilmClick: (String) -> Unit) {
    Column {
        // Отображаем VariantCode (добавлено по заданию)
        Text(
            text = "VariantCode: GHIBLI-FILMS-MOD_E21_DEEP_LINK",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.labelMedium
        )
        LazyColumn {
            items(films) { film ->
                FilmItem(film = film, onClick = { onFilmClick(film.id) })
            }
        }
    }
}

@Composable
fun FilmItem(film: Film, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            if (!film.imageUrl.isNullOrEmpty()) {
                AsyncImage(
                    model = film.imageUrl,
                    contentDescription = film.title,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Text(
                text = film.title,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = film.description.take(100) + "...",
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 3
            )
        }
    }
}

@Composable
fun ErrorMessage(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = message, color = MaterialTheme.colorScheme.error)
        Button(onClick = onRetry) {
            Text("Повторить")
        }
    }
}