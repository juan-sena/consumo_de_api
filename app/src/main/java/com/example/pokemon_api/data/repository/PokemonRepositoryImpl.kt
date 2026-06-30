package com.example.pokemon_api.data.repository

import com.example.pokemon_api.data.mapper.toDomain
import com.example.pokemon_api.data.remote.api.PokemonApiService
import com.example.pokemon_api.domain.model.Pokemon
import com.example.pokemon_api.domain.repository.PokemonRepository
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(

    private val api: PokemonApiService

) : PokemonRepository {

    override suspend fun getPokemons(): List<Pokemon> {

        val response = api.getPokemons()

        return response.results.map { pokemonDto ->

            pokemonDto.toDomain()

        }

    }

    override suspend fun getPokemonByName(
        name: String
    ): Pokemon {

        return api.getPokemonByName(name).toDomain()

    }

}