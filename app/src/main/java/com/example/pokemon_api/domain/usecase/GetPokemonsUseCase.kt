package com.example.pokemon_api.domain.usecase

import com.example.pokemon_api.domain.model.Pokemon
import com.example.pokemon_api.domain.repository.PokemonRepository
import javax.inject.Inject

class GetPokemonsUseCase @Inject constructor(

    private val repository: PokemonRepository

) {

    suspend operator fun invoke(): List<Pokemon> {

        return repository.getPokemons()

    }

}