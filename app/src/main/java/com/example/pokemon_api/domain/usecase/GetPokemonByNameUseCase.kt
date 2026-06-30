package com.example.pokemon_api.domain.usecase

import com.example.pokemon_api.domain.model.Pokemon
import com.example.pokemon_api.domain.repository.PokemonRepository
import javax.inject.Inject

class GetPokemonByNameUseCase @Inject constructor(

    private val repository: PokemonRepository

) {

    suspend operator fun invoke(
        name: String
    ): Pokemon {

        return repository.getPokemonByName(name)

    }

}