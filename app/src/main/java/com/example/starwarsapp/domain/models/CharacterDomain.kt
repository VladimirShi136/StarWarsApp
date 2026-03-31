package com.example.starwarsapp.domain.models

/**
 * Доменная модель персонажа Star Wars.
 */
data class CharacterDomain(
    /** Уникальный идентификатор персонажа */
    val id: Int,
    /** Имя */
    val name: String,
    /** Рост */
    val height: String,
    /** Вес */
    val mass: String,
    /** Цвет волос */
    val hairColor: String,
    /** Цвет кожи */
    val skinColor: String,
    /** Цвет глаз */
    val eyeColor: String,
    /** Год рождения */
    val birthYear: String,
    /** Пол */
    val gender: String,
    /** URL родной планеты */
    val homeworldUrl: String,
    /** Название родной планеты */
    val homeworldName: String,
    /** Количество фильмов */
    val filmCount: Int,
    /** Количество видов */
    val speciesCount: Int
) {
    /**
     * Извлекает идентификатор планеты из её URL.
     */
    val homeworldId: Int
        get() = homeworldUrl.split("/").last { it.isNotEmpty() }.toInt()
}