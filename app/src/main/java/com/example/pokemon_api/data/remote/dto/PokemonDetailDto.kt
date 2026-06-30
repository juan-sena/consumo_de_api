package com.example.pokemon_api.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PokemonDetailDto(

    @Json(name = "name")
    val name: String,

    @Json(name = "height")
    val height: Int,

    @Json(name = "weight")
    val weight: Int,

    @Json(name = "sprites")
    val sprites: SpritesDto,

    @Json(name = "types")
    val types: List<PokemonTypeSlotDto>

)