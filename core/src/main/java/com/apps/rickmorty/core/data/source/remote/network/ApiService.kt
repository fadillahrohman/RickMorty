package com.apps.rickmorty.core.data.source.remote.network

import com.apps.rickmorty.core.data.source.remote.response.CharacterListResponse
import com.apps.rickmorty.core.data.source.remote.response.CharacterResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("character")
    suspend fun getCharacters(): CharacterListResponse

    @GET("character/{id}")
    suspend fun getCharacterDetail(@Path("id") id: Int): CharacterResponse
}