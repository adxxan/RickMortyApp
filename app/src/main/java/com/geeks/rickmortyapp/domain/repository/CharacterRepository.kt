package com.geeks.rickmortyapp.domain.repository

import androidx.paging.PagingData
import com.geeks.rickmortyapp.domain.model.Character
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getCharactersPaging(): Flow<PagingData<Character>>
    suspend fun getCharacterById(id: Int): Character
}
