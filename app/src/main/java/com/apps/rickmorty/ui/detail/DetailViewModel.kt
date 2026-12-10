package com.apps.rickmorty.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.apps.rickmorty.core.domain.model.RmCharacter
import com.apps.rickmorty.core.domain.usecase.CharacterUseCase
import kotlinx.coroutines.launch

class DetailViewModel(private val useCase: CharacterUseCase) : ViewModel() {
    fun detail(id: Int) = useCase.getCharacterDetail(id).asLiveData()
    fun isFavorite(id: Int) = useCase.isFavorite(id).asLiveData()

    fun setFavorite(character: RmCharacter, state: Boolean) {
        viewModelScope.launch { useCase.setFavorite(character, state) }
    }
}
