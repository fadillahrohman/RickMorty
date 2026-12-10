package com.apps.rickmorty.core.data.source.local

import com.apps.rickmorty.core.data.source.local.entity.CharacterEntity
import com.apps.rickmorty.core.data.source.local.room.CharacterDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class LocalDataSource(private val characterDao: CharacterDao) {

    fun getFavorites(): Flow<List<CharacterEntity>> = characterDao.getFavorites()

    fun isFavorite(id: Int): Flow<Boolean> = characterDao.isFavorite(id)

    suspend fun insert(character: CharacterEntity) = withContext(Dispatchers.IO) {
        characterDao.insert(character)
    }

    suspend fun delete(character: CharacterEntity) = withContext(Dispatchers.IO) {
        characterDao.delete(character)
    }
}
