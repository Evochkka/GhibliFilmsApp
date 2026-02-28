package com.example.ghiblifilmsapp.domain.model

data class FilmDetail(
    val id: String,
    val title: String,
    val description: String,
    val director: String,
    val producer: String,
    val releaseDate: String,
    val rtScore: String,
    val imageUrl: String?,
    val bannerUrl: String?
)