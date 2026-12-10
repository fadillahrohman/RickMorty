package com.apps.rickmorty.core.data.source.remote.response

import com.google.gson.annotations.SerializedName

data class CharacterListResponse(
    @SerializedName("results") val results: List<CharacterResponse>
)

data class CharacterResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String?,
    @SerializedName("status") val status: String?,
    @SerializedName("species") val species: String?,
    @SerializedName("type") val type: String?,
    @SerializedName("gender") val gender: String?,
    @SerializedName("origin") val origin: PlaceResponse?,
    @SerializedName("location") val location: PlaceResponse?,
    @SerializedName("image") val image: String?,
    @SerializedName("episode") val episode: List<String>?
)

data class PlaceResponse(
    @SerializedName("name") val name: String?
)