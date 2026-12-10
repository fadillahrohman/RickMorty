package com.apps.rickmorty.core.domain.usecase

import com.apps.rickmorty.core.domain.model.RmCharacter
import com.apps.rickmorty.core.domain.repository.ICharacterRepository
import kotlinx.coroutines.flow.Flow

class CharacterInteractor(
    private val repository: ICharacterRepository
) : CharacterUseCase {
    override fun getCharacters() = repository.getCharacters()
    override fun getCharacterDetail(id: Int) = repository.getCharacterDetail(id)
    override fun getFavoriteCharacters() = repository.getFavoriteCharacters()
    override fun isFavorite(id: Int): Flow<Boolean> = repository.isFavorite(id)
    override suspend fun setFavorite(character: RmCharacter, state: Boolean) {
        if (state) repository.addFavorite(character)
        else repository.removeFavorite(character)
    }
}
