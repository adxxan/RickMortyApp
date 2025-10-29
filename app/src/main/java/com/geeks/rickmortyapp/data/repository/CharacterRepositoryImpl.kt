package com.geeks.rickmortyapp.data.repository

import com.geeks.rickmortyapp.data.api.RickAndMortyApi
import com.geeks.rickmortyapp.data.mapper.CharacterMapper
import com.geeks.rickmortyapp.data.pagging.CharacterPagingSource
import com.geeks.rickmortyapp.domain.model.Character
import com.geeks.rickmortyapp.domain.repository.CharacterRepository

class CharacterRepositoryImpl(
    private val api: RickAndMortyApi
) : CharacterRepository {

    override suspend fun getAllCharacters(): List<Character> {
        val response = api.getAllCharacters(page = 1)
        return CharacterMapper.mapList(response.results)
    }

    override suspend fun getCharacterById(id: Int): Character {
        val response = api.getCharacterById(id)
        return CharacterMapper.map(response)
    }

    fun getCharacterPagingSource(): CharacterPagingSource {
        return CharacterPagingSource(api)
    }
}
