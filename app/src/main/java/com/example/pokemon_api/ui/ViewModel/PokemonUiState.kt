package com.example.pokemon_api.ui.viewmodel

import com.example.pokemon_api.domain.model.Pokemon

data class PokemonUiState(

    val isLoading: Boolean = false,

    val pokemons: List<Pokemon> = emptyList(),

    val errorMessage: String = ""

)