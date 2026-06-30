package com.example.pokemon_api.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PokemonDto(

    @Json(name = "name")
    val name: String,

    @Json(name = "url")
    val url: String

)