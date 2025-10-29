package com.geeks.rickmortyapp.presentation.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.geeks.rickmortyapp.domain.usecase.GetPagedCharactersUseCase

class CharacterPagingViewModel(
    private val getPagedCharactersUseCase: GetPagedCharactersUseCase
) : ViewModel() {

    val pagedCharacters = getPagedCharactersUseCase().cachedIn(viewModelScope)
}
