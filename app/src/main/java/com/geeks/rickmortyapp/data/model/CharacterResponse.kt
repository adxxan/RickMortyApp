package com.geeks.rickmortyapp.data.model

import com.google.gson.annotations.SerializedName

data class CharacterResponse(
    @SerializedName("info") val info: Info,
    @SerializedName("results") val results: List<Character>
)

data class Info(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String?,
    val gender: String?,
    val origin: Origin,
    val location: Location,
    val image: String
)

data class Origin(val name: String)
data class Location(val name: String)
