package com.geeks.rickmortyapp.data.api

import com.geeks.rickmortyapp.data.model.CharacterResponse
import com.geeks.rickmortyapp.data.model.Character
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApi {
    @GET("character")
    suspend fun getAllCharacters(
        @Query("page") page: Int
    ): CharacterResponse

    @GET("character/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Character
}
