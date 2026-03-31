package com.example.starwarsapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Класс для хранения информации о персонаже Star Wars в базе данных.
 */
@Entity(tableName = "characters")
data class CharacterEntity(
    /** Идентификатор персонажа */
    @PrimaryKey
    val id: Int,
    /** Название персонажа */
    val name: String,
    /** Рост персонажа */
    val height: String,
    /** Масса персонажа */
    val mass: String,
    /** Цвет волос персонажа */
    val hairColor: String,
    /** Цвет кожи персонажа */
    val skinColor: String,
    /** Цвет глаз персонажа */
    val eyeColor: String,
    /** Год рождения персонажа */
    val birthYear: String,
    /** Гендер персонажа */
    val gender: String,
    /** Ссылка на планету, в которой проживает персонаж */
    val homeworldUrl: String,
    /** Название планеты, в которой проживает персонаж */
    val homeworldName: String = "",
    /** Фильмы, в которых персонаж участвовал */
    val films: String,
    /** Описание персонажей */
    val species: String
)