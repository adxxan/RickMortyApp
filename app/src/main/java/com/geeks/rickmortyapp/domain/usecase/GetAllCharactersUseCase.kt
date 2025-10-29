package com.geeks.rickmortyapp.domain.usecase

import androidx.paging.PagingData
import com.geeks.rickmortyapp.domain.model.Character
import com.geeks.rickmortyapp.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow

class GetAllCharactersUseCase(
    private val repository: CharacterRepository
) {
    operator fun invoke(): Flow<PagingData<Character>> {
        return repository.getCharactersPaging()
    }
}
