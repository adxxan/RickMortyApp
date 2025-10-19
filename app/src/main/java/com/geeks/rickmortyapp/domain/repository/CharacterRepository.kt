package com.geeks.rickmortyapp.domain.repository

import com.geeks.rickmortyapp.data.model.CharacterResponse

interface CharacterRepository {
    suspend fun getAllCharacters(): CharacterResponse
}
