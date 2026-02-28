package com.example.ghiblifilmsapp.domain.model

data class Film(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String?
)