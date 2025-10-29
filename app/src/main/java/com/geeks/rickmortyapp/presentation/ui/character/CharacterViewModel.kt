package com.geeks.rickmortyapp.presentation.ui.character

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.geeks.rickmortyapp.domain.model.Character
import com.geeks.rickmortyapp.domain.usecase.GetAllCharactersUseCase
import kotlinx.coroutines.flow.Flow

class CharacterViewModel(
    getAllCharactersUseCase: GetAllCharactersUseCase
) : ViewModel() {

    val charactersFlow: Flow<PagingData<Character>> =
        getAllCharactersUseCase().cachedIn(viewModelScope)
}
