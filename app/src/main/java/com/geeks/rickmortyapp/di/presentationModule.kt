package com.geeks.rickmortyapp.di

import com.geeks.rickmortyapp.presentation.ui.character.CharacterViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    viewModel { CharacterViewModel(get()) }
}
