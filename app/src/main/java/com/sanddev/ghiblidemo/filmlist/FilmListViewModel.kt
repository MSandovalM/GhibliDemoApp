package com.sanddev.ghiblidemo.filmlist

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sanddev.ghiblidemo.R
import com.sanddev.ghiblidemo.api.ApiResponseStatus
import com.sanddev.ghiblidemo.models.Film
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FilmListViewModel: ViewModel() {

    private val _filmList = MutableLiveData<List<Film>>()
    val filmList: LiveData<List<Film>>
        get() {
            return _filmList
        }

    private val _status = MutableLiveData<ApiResponseStatus<List<Film>>>()
    val status: LiveData<ApiResponseStatus<List<Film>>>
        get() {
            return _status
        }


    private val filmRepository = FilmRepository()

    init {
        getFilmCollection()
    }

    fun getFilmCollection() {
        viewModelScope.launch {
            _status.value = ApiResponseStatus.Loading()
            handleResponseStatus(filmRepository.downloadFilms())
        }
    }

    private fun handleResponseStatus(apiResponseStatus: ApiResponseStatus<List<Film>>) {
        if (apiResponseStatus is ApiResponseStatus.Success){
            _filmList.value = apiResponseStatus.data
        }
        _status.value = apiResponseStatus
    }

}