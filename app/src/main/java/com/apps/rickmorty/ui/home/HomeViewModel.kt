package com.apps.rickmorty.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.apps.rickmorty.core.domain.usecase.CharacterUseCase

class HomeViewModel(useCase: CharacterUseCase) : ViewModel() {
    val characters = useCase.getCharacters().asLiveData()
}
