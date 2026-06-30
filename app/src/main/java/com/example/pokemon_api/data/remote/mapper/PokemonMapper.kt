package com.example.pokemon_api.data.mapper

import com.example.pokemon_api.data.remote.dto.PokemonDto
import com.example.pokemon_api.domain.model.Pokemon

fun PokemonDto.toDomain(): Pokemon {

    return Pokemon(

        name = name,

        url = url

    )

}