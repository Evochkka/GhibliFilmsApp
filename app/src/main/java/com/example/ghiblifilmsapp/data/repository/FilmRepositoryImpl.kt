package com.example.ghiblifilmsapp.data.repository

import com.example.ghiblifilmsapp.data.mapper.toFilm
import com.example.ghiblifilmsapp.data.mapper.toFilmDetail
import com.example.ghiblifilmsapp.data.remote.GhibliApi
import com.example.ghiblifilmsapp.domain.model.Film
import com.example.ghiblifilmsapp.domain.model.FilmDetail
import com.example.ghiblifilmsapp.domain.repository.FilmRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FilmRepositoryImpl @Inject constructor(
    private val api: GhibliApi
) : FilmRepository {

    override suspend fun getFilms(): List<Film> {
        return api.getFilms().map { it.toFilm() }
    }

    override suspend fun getFilmDetail(id: String): FilmDetail {
        return api.getFilm(id).toFilmDetail()
    }
}
