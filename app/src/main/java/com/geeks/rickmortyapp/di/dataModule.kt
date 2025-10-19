package com.geeks.rickmortyapp.di

import com.geeks.rickmortyapp.data.repository.CharacterRepositoryImpl
import com.geeks.rickmortyapp.domain.repository.CharacterRepository
import org.koin.dsl.module

val dataModule = module {
    single<CharacterRepository> { CharacterRepositoryImpl(get()) }
}
