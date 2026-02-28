package com.example.ghiblifilmsapp.domain.repository

import com.example.ghiblifilmsapp.domain.model.Film
import com.example.ghiblifilmsapp.domain.model.FilmDetail

interface FilmRepository {
    suspend fun getFilms(): List<Film>
    suspend fun getFilmDetail(id: String): FilmDetail
}