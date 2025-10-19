package com.geeks.rickmortyapp.presentation.ui.character

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.geeks.rickmortyapp.domain.usecase.GetAllCharactersUseCase

class CharacterViewModelFactory(
    private val getAllCharactersUseCase: GetAllCharactersUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CharacterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CharacterViewModel(getAllCharactersUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
