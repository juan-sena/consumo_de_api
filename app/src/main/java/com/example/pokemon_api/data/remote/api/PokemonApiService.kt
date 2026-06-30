package com.example.pokemon_api.data.remote.api

import com.example.pokemon_api.data.remote.dto.PokemonDetailDto
import com.example.pokemon_api.data.remote.dto.PokemonResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApiService {

    @GET("pokemon")
    suspend fun getPokemons(
        @Query("limit") limit: Int = 10
    ): PokemonResponseDto

    @GET("pokemon/{name}")
    suspend fun getPokemonByName(
        @Path("name") name: String
    ): PokemonDetailDto

}