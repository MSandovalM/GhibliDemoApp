package com.sanddev.ghiblidemo.filmlist

import com.sanddev.ghiblidemo.models.Film

data class FilmSection (
    val title: String,
    val films: List<Film>
)