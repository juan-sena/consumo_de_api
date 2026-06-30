package com.example.pokemon_api.domain.repository

import com.example.pokemon_api.domain.model.Pokemon

interface PokemonRepository {

    suspend fun getPokemons(): List<Pokemon>

    suspend fun getPokemonByName(
        name: String
    ): Pokemon

}