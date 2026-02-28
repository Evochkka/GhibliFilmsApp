package com.example.ghiblifilmsapp.data.mapper

import com.example.ghiblifilmsapp.data.dto.FilmDto
import com.example.ghiblifilmsapp.domain.model.Film
import com.example.ghiblifilmsapp.domain.model.FilmDetail

fun FilmDto.toFilm(): Film = Film(
    id = id,
    title = title,
    description = description,
    imageUrl = image ?: movieBanner
)

fun FilmDto.toFilmDetail(): FilmDetail = FilmDetail(
    id = id,
    title = title,
    description = description,
    director = director,
    producer = producer,
    releaseDate = releaseDate,
    rtScore = rtScore,
    imageUrl = image,
    bannerUrl = movieBanner
)