package com.apps.rickmorty.core.data.source.local.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.apps.rickmorty.core.data.source.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Query("SELECT * FROM favorite_character")
    fun getFavorites(): Flow<List<CharacterEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_character WHERE id = :id)")
    fun isFavorite(id: Int): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(character: CharacterEntity)

    @Delete
    fun delete(character: CharacterEntity)
}
