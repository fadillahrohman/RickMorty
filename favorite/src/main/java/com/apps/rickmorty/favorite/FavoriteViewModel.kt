package com.apps.rickmorty.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.apps.rickmorty.core.domain.usecase.CharacterUseCase

class FavoriteViewModel(useCase: CharacterUseCase) : ViewModel() {
    val favorites = useCase.getFavoriteCharacters().asLiveData()
}
