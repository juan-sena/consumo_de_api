package com.example.pokemon_api.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PokemonResponseDto(

    @Json(name = "count")
    val count: Int,

    @Json(name = "next")
    val next: String?,

    @Json(name = "previous")
    val previous: String?,

    @Json(name = "results")
    val results: List<PokemonDto>

)