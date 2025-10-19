package com.geeks.rickmortyapp.domain.usecase

import com.geeks.rickmortyapp.domain.repository.CharacterRepository

class GetAllCharactersUseCase(private val repository: CharacterRepository) {
    suspend operator fun invoke() = repository.getAllCharacters()
}

