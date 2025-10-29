package com.geeks.rickmortyapp.presentation.mainUI

import android.os.Bundle
import androidx.activity.viewModels
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.paging.LoadState
import androidx.recyclerview.widget.LinearLayoutManager
import com.geeks.rickmortyapp.databinding.ActivityMainBinding
import com.geeks.rickmortyapp.data.repository.CharacterRepositoryImpl
import com.geeks.rickmortyapp.data.api.RickAndMortyApiService
import com.geeks.rickmortyapp.data.base.BaseActivity
import com.geeks.rickmortyapp.presentation.ui.character.CharacterViewModelFactory
import com.geeks.rickmortyapp.presentation.ui.character.CharacterViewModel
import com.geeks.rickmortyapp.domain.usecase.GetAllCharactersUseCase
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.collect

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CharacterAdapter

    private val viewModel: CharacterViewModel by viewModels {
        CharacterViewModelFactory(
            GetAllCharactersUseCase(
                CharacterRepositoryImpl(RickAndMortyApiService.api)
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = CharacterAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        lifecycleScope.launchWhenStarted {
            viewModel.charactersFlow.collectLatest { pagingData ->
                adapter.submitData(pagingData)
            }
        }

        lifecycleScope.launchWhenStarted {
            adapter.loadStateFlow.collect { loadStates ->
                binding.progressBar.isVisible = loadStates.refresh is LoadState.Loading
            }
        }
    }
}
