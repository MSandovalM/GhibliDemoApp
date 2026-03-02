package com.sanddev.ghiblidemo.api

import com.sanddev.ghiblidemo.BASE_URL
import com.sanddev.ghiblidemo.FILMS_URL
import com.sanddev.ghiblidemo.api.dto.FilmDTO
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET


private val moshi = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(MoshiConverterFactory.create(moshi))
    .build()

interface ApiService {
    @GET(FILMS_URL)
    suspend fun getAllFilms(): List<FilmDTO>
}

object FilmsApi {
    val retrofitService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}