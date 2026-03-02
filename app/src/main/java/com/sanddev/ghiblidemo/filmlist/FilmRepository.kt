package com.sanddev.ghiblidemo.filmlist

import com.sanddev.ghiblidemo.api.ApiResponseStatus
import com.sanddev.ghiblidemo.api.FilmsApi.retrofitService
import com.sanddev.ghiblidemo.api.dto.FilmDTOMapper
import com.sanddev.ghiblidemo.api.makeNetworkCall
import com.sanddev.ghiblidemo.models.Film

class FilmRepository {

    suspend fun downloadFilms(): ApiResponseStatus<List<Film>> = makeNetworkCall {
        val filmDTOList = retrofitService.getAllFilms()
        val filmDTOMapper = FilmDTOMapper()
        filmDTOMapper.fromFilmDTOListToFilmDomainList(filmDTOList)
    }

}