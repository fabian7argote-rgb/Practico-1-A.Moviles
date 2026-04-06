package com.example.mypractico.model

data class Ingredient(
    val name: String,
    val quantity: String
)

data class Recipe(
    val id: Int,
    val name: String,
    val ingredients: List<Ingredient>
)

