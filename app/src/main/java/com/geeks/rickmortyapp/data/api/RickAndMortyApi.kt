package com.geeks.rickmortyapp.data.api

import com.geeks.rickmortyapp.data.model.CharacterResponse
import retrofit2.http.GET

interface RickAndMortyApi {
    @GET("character")
    suspend fun getAllCharacters(): CharacterResponse
}
