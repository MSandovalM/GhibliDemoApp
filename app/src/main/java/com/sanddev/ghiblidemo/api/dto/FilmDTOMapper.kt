package com.sanddev.ghiblidemo.api.dto

import com.sanddev.ghiblidemo.models.Film

class FilmDTOMapper {

    private fun fromFilmDTOToFilmDomain(filmDTO: FilmDTO): Film {
        filmDTO.apply {
            return Film(
                id,
                title,
                originalTitle,
                originalTitleRomanised,
                image,
                movieBanner,
                description,
                director,
                producer,
                releaseDate,
                runningTime,
                rtScore,
                people,
                species,
                locations,
                vehicles,
                url
            )
        }
    }

    fun fromFilmDTOListToFilmDomainList(filmListDTO: List<FilmDTO>):List<Film>{
        return filmListDTO.map { filmDTO ->
            fromFilmDTOToFilmDomain(filmDTO)
        }
    }

}