package com.example.pokemon_api.data.mapper

import com.example.pokemon_api.data.remote.dto.PokemonDetailDto
import com.example.pokemon_api.domain.model.Pokemon

fun PokemonDetailDto.toDomain(): Pokemon {

    return Pokemon(

        name = name,

        image = sprites.frontDefault ?: "",

        height = height,

        weight = weight,

        type = types.firstOrNull()?.type?.name ?: ""

    )

}