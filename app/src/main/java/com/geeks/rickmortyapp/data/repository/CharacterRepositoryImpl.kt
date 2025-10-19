package com.geeks.rickmortyapp.data.repository

import com.geeks.rickmortyapp.data.api.RickAndMortyApi
import com.geeks.rickmortyapp.data.model.CharacterResponse
import com.geeks.rickmortyapp.domain.repository.CharacterRepository

class CharacterRepositoryImpl(
    private val api: RickAndMortyApi
) : CharacterRepository {
    override suspend fun getAllCharacters(): CharacterResponse {
        return api.getAllCharacters()
    }
}
