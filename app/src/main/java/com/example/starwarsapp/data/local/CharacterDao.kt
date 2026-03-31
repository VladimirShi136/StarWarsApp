package com.example.starwarsapp.data.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

/**
 * Интерфейс для взаимодействия с таблицей персонажей в базе данных.
 */
@Dao
interface CharacterDao {
    /**
     * Получение всех персонажей для использования в Paging 3.
     */
    @Query("SELECT * FROM characters ORDER BY id ASC")
    fun getAllCharacters(): PagingSource<Int, CharacterEntity>

    /**
     * Поиск персонажей по имени (регистронезависимый) для использования в Paging 3.
     */
    @Query("SELECT * FROM characters WHERE name LIKE '%' || :query || '%' ORDER BY id ASC")
    fun searchCharacters(query: String): PagingSource<Int, CharacterEntity>

    /**
     * Поиск конкретного персонажа по его уникальному идентификатору.
     */
    @Query("SELECT * FROM characters WHERE id = :id")
    suspend fun getCharacterById(id: Int): CharacterEntity?

    /**
     * Вставка списка персонажей. Если персонаж уже существует, он будет перезаписан.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(characters: List<CharacterEntity>)

    /**
     * Вставка или обновление информации об одном персонаже.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(character: CharacterEntity)

    /**
     * Полная очистка таблицы персонажей.
     */
    @Query("DELETE FROM characters")
    suspend fun clearAll()
}