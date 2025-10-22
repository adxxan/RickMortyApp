package com.geeks.rickmortyapp.data.api

import com.geeks.rickmortyapp.data.model.CharacterResponse
import com.geeks.rickmortyapp.data.model.Character
import retrofit2.http.GET
import retrofit2.http.Path

interface RickAndMortyApi {
    @GET("character")
    suspend fun getAllCharacters(): CharacterResponse

    @GET("character/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Character
}
