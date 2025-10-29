package com.geeks.rickmortyapp.presentation.mainUI

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.geeks.rickmortyapp.data.api.RickAndMortyApiService
import com.geeks.rickmortyapp.data.repository.CharacterRepositoryImpl
import com.geeks.rickmortyapp.data.pagging.CharacterPagingSource
import com.geeks.rickmortyapp.databinding.ActivityMainBinding
import com.geeks.rickmortyapp.domain.usecase.GetPagedCharactersUseCase
import com.geeks.rickmortyapp.presentation.ui.CharacterPagingViewModel
import com.geeks.rickmortyapp.presentation.ui.CharacterPagingViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CharacterPagingAdapter

    private val viewModel: CharacterPagingViewModel by viewModels {
        CharacterPagingViewModelFactory(
            GetPagedCharactersUseCase(
                CharacterRepositoryImpl(RickAndMortyApiService.api).getCharacterPagingSource()
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observePagedCharacters()
    }

    private fun setupRecyclerView() {
        adapter = CharacterPagingAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observePagedCharacters() {
        lifecycleScope.launch {
            viewModel.pagedCharacters.collectLatest { pagingData ->
                adapter.submitData(pagingData)
            }
        }
    }
}
