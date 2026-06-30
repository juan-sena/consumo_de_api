package com.example.pokemon_api.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.pokemon_api.domain.model.Pokemon

@Composable
fun PokemonCard(
    pokemon: Pokemon
) {

    Card(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Row(
            modifier = Modifier.padding(12.dp)
        ) {

            if (pokemon.image.isNotEmpty()) {

                AsyncImage(
                    model = pokemon.image,
                    contentDescription = pokemon.name,
                    modifier = Modifier.size(100.dp)
                )

                Spacer(
                    modifier = Modifier.width(12.dp)
                )

            }

            Column {

                Text(
                    text = pokemon.name.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.titleMedium
                )

                if (pokemon.type.isNotEmpty()) {

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        text = "Tipo: ${pokemon.type.replaceFirstChar { it.uppercase() }}"
                    )

                    Text(
                        text = "Altura: ${pokemon.height}"
                    )

                    Text(
                        text = "Peso: ${pokemon.weight}"
                    )

                }

            }

        }

    }

}