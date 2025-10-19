package com.geeks.rickmortyapp.data.model

import java.io.Serializable

data class CharacterResponse(
    val results: List<Character>
)

data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val image: String,
    val origin: Origin,
    val location: Location
) : Serializable

data class Origin(
    val name: String,
    val url: String
) : Serializable

data class Location(
    val name: String,
    val url: String
) : Serializable
