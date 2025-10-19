package com.geeks.rickmortyapp.domain.repository

import com.geeks.rickmortyapp.domain.model.Character

interface CharacterRepository {
    suspend fun getAllCharacters(): List<Character>
}
