package com.example.starwarsapp.data.models

import com.google.gson.annotations.SerializedName

/**
 * Объект передачи данных (DTO) для персонажа Star Wars.
 */
data class CharacterDto(
    /** Имя персонажа */
    @SerializedName("name")
    val name: String,
    /** Рост */
    @SerializedName("height")
    val height: String,
    /** Масса/вес */
    @SerializedName("mass")
    val mass: String,
    /** Цвет волос */
    @SerializedName("hair_color")
    val hairColor: String,
    /** Цвет кожи */
    @SerializedName("skin_color")
    val skinColor: String,
    /** Цвет глаз */
    @SerializedName("eye_color")
    val eyeColor: String,
    /** Год рождения */
    @SerializedName("birth_year")
    val birthYear: String,
    /** Пол */
    @SerializedName("gender")
    val gender: String,
    /** URL родной планеты */
    @SerializedName("homeworld")
    val homeworld: String,
    /** Список URL фильмов */
    @SerializedName("films")
    val films: List<String>,
    /** Список URL видов (species) */
    @SerializedName("species")
    val species: List<String>,
    /** Уникальный URL персонажа */
    @SerializedName("url")
    val url: String
) {
    /**
     * Извлекает целочисленный идентификатор из URL персонажа.
     */
    val id: Int
        get() = url.split("/").last { it.isNotEmpty() }.toInt()
}

/**
 * Модель ответа API для списка людей (персонажей).
 */
data class PeopleResponse(
    /** Общее количество персонажей в базе данных API */
    @SerializedName("count")
    val count: Int,
    /** URL следующей страницы результатов */
    @SerializedName("next")
    val next: String?,
    /** URL предыдущей страницы результатов */
    @SerializedName("previous")
    val previous: String?,
    /** Список персонажей на текущей странице */
    @SerializedName("results")
    val results: List<CharacterDto>
)