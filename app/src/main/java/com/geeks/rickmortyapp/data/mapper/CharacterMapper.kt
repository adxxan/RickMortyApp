package com.geeks.rickmortyapp.data.mapper

import com.geeks.rickmortyapp.data.model.Character as ApiCharacter
import com.geeks.rickmortyapp.domain.model.Character

object CharacterMapper {

    fun map(apiCharacter: ApiCharacter): Character {
        return Character(
            id = apiCharacter.id,
            name = apiCharacter.name,
            status = apiCharacter.status,
            species = apiCharacter.species,
            type = apiCharacter.type ?: "",
            gender = apiCharacter.gender ?: "",
            origin = apiCharacter.origin.name,
            location = apiCharacter.location.name,
            image = apiCharacter.image
        )
    }

    fun mapList(apiCharacters: List<ApiCharacter>): List<Character> =
        apiCharacters.map { map(it) }
}
