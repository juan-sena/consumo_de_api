package com.example.pokemon_api.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokemon_api.domain.usecase.GetPokemonByNameUseCase
import com.example.pokemon_api.domain.usecase.GetPokemonsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonViewModel @Inject constructor(

    private val getPokemonsUseCase: GetPokemonsUseCase,

    private val getPokemonByNameUseCase: GetPokemonByNameUseCase

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(PokemonUiState())

    val uiState: StateFlow<PokemonUiState> =
        _uiState.asStateFlow()

    init {

        getPokemons()

    }

    private fun getPokemons() {

        viewModelScope.launch {

            try {

                _uiState.value = PokemonUiState(
                    isLoading = true
                )

                val pokemons =
                    getPokemonsUseCase()

                _uiState.value = PokemonUiState(
                    isLoading = false,
                    pokemons = pokemons
                )

            } catch (e: Exception) {

                _uiState.value = PokemonUiState(
                    isLoading = false,
                    errorMessage = e.message ?: "Error desconocido"
                )

            }

        }

    }

    fun searchPokemon(
        name: String
    ) {

        viewModelScope.launch {

            try {

                _uiState.value = _uiState.value.copy(
                    isLoading = true,
                    errorMessage = ""
                )

                val pokemon =
                    getPokemonByNameUseCase(name)

                _uiState.value = PokemonUiState(
                    isLoading = false,
                    pokemons = listOf(pokemon)
                )

            } catch (e: Exception) {

                _uiState.value = PokemonUiState(
                    isLoading = false,
                    errorMessage = "Pokémon no encontrado"
                )

            }

        }

    }
    fun loadPokemons() {

        getPokemons()

    }

}