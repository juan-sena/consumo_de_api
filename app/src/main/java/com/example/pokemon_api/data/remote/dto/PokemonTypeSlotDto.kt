package com.example.pokemon_api.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PokemonTypeSlotDto(

    @Json(name = "type")
    val type: TypeDto

)