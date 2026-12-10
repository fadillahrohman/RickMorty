package com.apps.rickmorty.core.utils

import com.apps.rickmorty.core.data.source.local.entity.CharacterEntity
import com.apps.rickmorty.core.data.source.remote.response.CharacterResponse
import com.apps.rickmorty.core.domain.model.RmCharacter

fun CharacterResponse.toDomain() = RmCharacter(
    id = id,
    name = name.orEmpty(),
    status = status.orEmpty(),
    species = species.orEmpty(),
    type = type.orEmpty(),
    gender = gender.orEmpty(),
    origin = origin?.name.orEmpty(),
    location = location?.name.orEmpty(),
    image = image.orEmpty(),
    episodeCount = episode?.size ?: 0
)

fun CharacterEntity.toDomain() = RmCharacter(
    id = id,
    name = name,
    status = status,
    species = species,
    type = type,
    gender = gender,
    origin = origin,
    location = location,
    image = image,
    episodeCount = episodeCount,
    isFavorite = true
)

fun RmCharacter.toEntity() = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    type = type,
    gender = gender,
    origin = origin,
    location = location,
    image = image,
    episodeCount = episodeCount
)