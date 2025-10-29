package com.geeks.rickmortyapp.presentation.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.geeks.rickmortyapp.domain.usecase.GetPagedCharactersUseCase

class CharacterPagingViewModelFactory(
    private val getPagedCharactersUseCase: GetPagedCharactersUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CharacterPagingViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CharacterPagingViewModel(getPagedCharactersUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
