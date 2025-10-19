package com.geeks.rickmortyapp.presentation.mainUI

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.geeks.rickmortyapp.data.model.Character
import com.geeks.rickmortyapp.databinding.ActivityCharacterDetailBinding

class CharacterDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCharacterDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCharacterDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val character = intent.getSerializableExtra("character") as Character

        binding.name.text = character.name
        binding.status.text = character.status
        binding.species.text = character.species
        binding.gender.text = character.gender
        binding.origin.text = character.origin.name
        binding.location.text = character.location.name
        binding.image.load(character.image)
    }
}
