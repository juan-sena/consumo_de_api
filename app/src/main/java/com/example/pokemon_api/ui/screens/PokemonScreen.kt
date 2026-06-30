package com.example.pokemon_api.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.pokemon_api.ui.sections.PokemonListSection
import com.example.pokemon_api.ui.viewmodel.PokemonViewModel

@Composable
fun PokemonScreen(
    viewModel: PokemonViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    var pokemonName by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Pokémon",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = pokemonName,
            onValueChange = {
                pokemonName = it
            },
            label = {
                Text("Nombre del Pokémon")
            },
            modifier = Modifier.padding(top = 16.dp)
        )

        Button(
            onClick = {

                if (pokemonName.isNotBlank()) {

                    viewModel.searchPokemon(
                        pokemonName.lowercase().trim()
                    )

                }

            },
            modifier = Modifier.padding(top = 12.dp)
        ) {

            Text("Buscar")

        }
        Button(
            onClick = {

                pokemonName = ""

                viewModel.loadPokemons()

            },
            modifier = Modifier.padding(top = 8.dp)
        ) {

            Text("Mostrar todos")

        }

        PokemonListSection(
            isLoading = uiState.isLoading,
            pokemons = uiState.pokemons,
            errorMessage = uiState.errorMessage
        )

    }

}