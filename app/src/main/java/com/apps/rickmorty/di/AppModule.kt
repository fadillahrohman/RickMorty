package com.apps.rickmorty.di

import com.apps.rickmorty.ui.detail.DetailViewModel
import com.apps.rickmorty.ui.home.HomeViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel { HomeViewModel(get()) }
    viewModel { DetailViewModel(get()) }
}
