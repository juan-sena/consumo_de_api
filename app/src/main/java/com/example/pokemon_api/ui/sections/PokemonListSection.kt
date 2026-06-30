package com.example.pokemon_api.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.pokemon_api.domain.model.Pokemon
import com.example.pokemon_api.ui.components.ErrorView
import com.example.pokemon_api.ui.components.LoadingView
import com.example.pokemon_api.ui.components.PokemonCard

@Composable
fun PokemonListSection(

    isLoading: Boolean,

    pokemons: List<Pokemon>,

    errorMessage: String

) {

    when {

        isLoading -> {

            LoadingView()

        }

        errorMessage.isNotEmpty() -> {

            ErrorView(
                message = errorMessage
            )

        }

        else -> {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(pokemons) { pokemon ->

                    PokemonCard(
                        pokemon = pokemon
                    )

                }

            }

        }

    }

}