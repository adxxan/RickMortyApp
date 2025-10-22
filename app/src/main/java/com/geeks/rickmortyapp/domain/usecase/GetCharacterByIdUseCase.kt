package com.geeks.rickmortyapp.domain.usecase

import com.geeks.rickmortyapp.domain.model.Character
import com.geeks.rickmortyapp.domain.repository.CharacterRepository

class GetCharacterByIdUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(id: Int): Character {
        return repository.getCharacterById(id)
    }
}
