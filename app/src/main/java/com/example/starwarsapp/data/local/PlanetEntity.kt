package com.example.starwarsapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Сущность базы данных для хранения информации о планете Star Wars.
 */
@Entity(tableName = "planets")
data class PlanetEntity(
    /** Идентификатор планеты */
    @PrimaryKey
    val id: Int,
    /** Название планеты */
    val name: String,
    /** Климат */
    val climate: String,
    /** Ландшафт */
    val terrain: String,
    /** Население */
    val population: String
)