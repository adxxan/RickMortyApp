package com.geeks.rickmortyapp.presentation.mainUI

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.geeks.rickmortyapp.data.api.RickAndMortyApiService
import com.geeks.rickmortyapp.data.repository.CharacterRepositoryImpl
import com.geeks.rickmortyapp.databinding.ActivityMainBinding
import com.geeks.rickmortyapp.domain.usecase.GetAllCharactersUseCase
import com.geeks.rickmortyapp.presentation.ui.character.CharacterViewModel
import com.geeks.rickmortyapp.presentation.ui.character.CharacterViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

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

        setupRecyclerView()
        observeCharacters()
        viewModel.loadCharacters()
    }

    private fun setupRecyclerView() {
        adapter = CharacterAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeCharacters() {
        lifecycleScope.launch {
            viewModel.characters.collectLatest { list ->
                adapter.submitList(list)
            }
        }
    }
}
