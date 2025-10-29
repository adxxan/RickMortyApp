package com.geeks.rickmortyapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.geeks.rickmortyapp.data.api.RickAndMortyApi
import com.geeks.rickmortyapp.data.mapper.CharacterMapper
import com.geeks.rickmortyapp.data.pagging.CharacterPagingSource
import com.geeks.rickmortyapp.domain.model.Character
import com.geeks.rickmortyapp.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow

class CharacterRepositoryImpl(
    private val api: RickAndMortyApi
) : CharacterRepository {

    override fun getCharactersPaging(): Flow<PagingData<Character>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { CharacterPagingSource(api) }
        ).flow
    }

    override suspend fun getCharacterById(id: Int): Character {
        val response = api.getCharacterById(id)
        return CharacterMapper.map(response)
    }
}
