package com.geeks.rickmortyapp.di

import com.geeks.rickmortyapp.domain.usecase.GetAllCharactersUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetAllCharactersUseCase(get()) }
}