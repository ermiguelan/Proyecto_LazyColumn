package com.example.proyecto_lazycolumn.data.model

data class Juego(
    val id: Int,
    val name: String,
    val rating: Double,
    val background_image: String,
    val released: String,
    val genres: List<Genero>
)
