package com.apps.rickmorty.core.domain.usecase

import com.apps.rickmorty.core.domain.model.RmCharacter
import com.apps.rickmorty.core.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface CharacterUseCase {
    fun getCharacters(): Flow<Resource<List<RmCharacter>>>
    fun getCharacterDetail(id: Int): Flow<Resource<RmCharacter>>
    fun getFavoriteCharacters(): Flow<List<RmCharacter>>
    fun isFavorite(id: Int): Flow<Boolean>
    suspend fun setFavorite(character: RmCharacter, state: Boolean)
}
