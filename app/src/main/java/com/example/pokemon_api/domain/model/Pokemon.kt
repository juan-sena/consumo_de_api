package com.example.pokemon_api.domain.model

data class Pokemon(

    val name: String,

    val url: String = "",

    val image: String = "",

    val height: Int = 0,

    val weight: Int = 0,

    val type: String = ""

)