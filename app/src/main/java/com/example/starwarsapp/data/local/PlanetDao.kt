package com.example.starwarsapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

/**
 * DAO для работы с таблицей планет Star Wars.
 */
@Dao
interface PlanetDao {
    /**
     * Получение информации о планете по её идентификатору.
     */
    @Query("SELECT * FROM planets WHERE id = :id")
    suspend fun getPlanetById(id: Int): PlanetEntity?

    /**
     * Сохранение информации о планете в базу данных.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(planet: PlanetEntity)
}