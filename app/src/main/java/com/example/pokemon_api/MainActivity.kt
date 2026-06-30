package com.example.pokemon_api

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.pokemon_api.ui.screens.PokemonScreen
import com.example.pokemon_api.ui.theme.PokeMon_APITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            PokeMon_APITheme {

                PokemonScreen()

            }

        }

    }

}