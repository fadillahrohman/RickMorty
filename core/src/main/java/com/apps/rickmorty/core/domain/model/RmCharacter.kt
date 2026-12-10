package com.apps.rickmorty.core.domain.model

data class RmCharacter (
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: String,
    val location: String,
    val image: String,
    val episodeCount: Int,
    val isFavorite: Boolean = false
)