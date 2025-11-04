package com.example.monstersapp.model

data class Monster(
    val attack: Int,
    val defense: Int,
    val hp: Int,
    val id: String,
    val imageUrl: String,
    val name: String,
    val speed: Int,
    val type: String
)