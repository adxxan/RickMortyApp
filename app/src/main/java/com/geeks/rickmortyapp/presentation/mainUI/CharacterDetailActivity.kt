package com.geeks.rickmortyapp.presentation.mainUI

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.geeks.rickmortyapp.databinding.ActivityCharacterDetailBinding
import com.geeks.rickmortyapp.domain.model.Character

class CharacterDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCharacterDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCharacterDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val character = intent.getParcelableExtra<Character>("character")

        character?.let {
            binding.nameTextView.text = it.name
            binding.statusTextView.text = it.status
            binding.speciesTextView.text = it.species
            binding.genderTextView.text = it.gender
            binding.originTextView.text = it.origin
            binding.locationTextView.text = it.location
            binding.imageView.load(it.image)
        }
    }
}
