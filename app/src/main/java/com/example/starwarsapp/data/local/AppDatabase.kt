package com.example.starwarsapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * Базовый класс для работы с базой данных Room.
 */
@Database(
    entities = [
        CharacterEntity::class, 
        PlanetEntity::class, 
        CharacterRemoteKeys::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // Определение абстрактных методов для получения DAOs
    abstract fun characterDao(): CharacterDao
    abstract fun planetDao(): PlanetDao
    abstract fun characterRemoteKeysDao(): CharacterRemoteKeysDao
}