package com.geeks.rickmortyapp.presentation.ui.character

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.geeks.rickmortyapp.data.model.Character
import com.geeks.rickmortyapp.domain.usecase.GetAllCharactersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CharacterViewModel(
    private val getAllCharactersUseCase: GetAllCharactersUseCase
) : ViewModel() {

    private val _characters = MutableStateFlow<List<Character>>(emptyList())
    val characters: StateFlow<List<Character>> = _characters

    fun loadCharacters() {
        viewModelScope.launch {
            val response = getAllCharactersUseCase()
            _characters.value = response.results
        }
    }
}
