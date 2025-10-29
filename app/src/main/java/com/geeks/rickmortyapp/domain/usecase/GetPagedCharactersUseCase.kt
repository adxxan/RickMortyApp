package com.geeks.rickmortyapp.domain.usecase

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.geeks.rickmortyapp.data.pagging.CharacterPagingSource
import com.geeks.rickmortyapp.domain.model.Character
import kotlinx.coroutines.flow.Flow

class GetPagedCharactersUseCase(
    private val pagingSource: CharacterPagingSource
) {
    operator fun invoke(): Flow<PagingData<Character>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { pagingSource }
        ).flow
    }
}
