package com.apps.rickmorty.core.data

import com.apps.rickmorty.core.data.source.local.LocalDataSource
import com.apps.rickmorty.core.data.source.remote.RemoteDataSource
import com.apps.rickmorty.core.data.source.remote.network.ApiResponse
import com.apps.rickmorty.core.domain.model.Resource
import com.apps.rickmorty.core.domain.model.RmCharacter
import com.apps.rickmorty.core.domain.repository.ICharacterRepository
import com.apps.rickmorty.core.utils.toDomain
import com.apps.rickmorty.core.utils.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart

class CharacterRepository(
    private val remote: RemoteDataSource,
    private val local: LocalDataSource
) : ICharacterRepository {

    override fun getCharacters(): Flow<Resource<List<RmCharacter>>> =
        remote.getCharacters()
            .map { res ->
                when (res) {
                    is ApiResponse.Success -> Resource.Success(res.data.map { it.toDomain() })
                    is ApiResponse.Empty -> Resource.Success(emptyList())
                    is ApiResponse.Error -> Resource.Error(res.message)
                }
            }
            .onStart { emit(Resource.Loading) }

    override fun getCharacterDetail(id: Int): Flow<Resource<RmCharacter>> =
        remote.getCharacterDetail(id)
            .map { res ->
                when (res) {
                    is ApiResponse.Success -> Resource.Success(res.data.toDomain())
                    is ApiResponse.Empty -> Resource.Error("Data tidak ditemukan")
                    is ApiResponse.Error -> Resource.Error(res.message)
                }
            }
            .onStart { emit(Resource.Loading) }

    override fun getFavoriteCharacters(): Flow<List<RmCharacter>> =
        local.getFavorites().map { list -> list.map { it.toDomain() } }

    override fun isFavorite(id: Int): Flow<Boolean> = local.isFavorite(id)

    override suspend fun addFavorite(character: RmCharacter) =
        local.insert(character.toEntity())

    override suspend fun removeFavorite(character: RmCharacter) =
        local.delete(character.toEntity())
}
