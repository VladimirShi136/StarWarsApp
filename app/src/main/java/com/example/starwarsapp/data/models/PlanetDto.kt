package com.example.starwarsapp.data.models

import com.google.gson.annotations.SerializedName

/**
 * Объект передачи данных (DTO) для планеты Star Wars.
 */
data class PlanetDto(
    /** Название планеты */
    @SerializedName("name")
    val name: String,
    /** Климат */
    @SerializedName("climate")
    val climate: String,
    /** Ландшафт */
    @SerializedName("terrain")
    val terrain: String,
    /** Население */
    @SerializedName("population")
    val population: String,
    /** Уникальный URL планеты */
    @SerializedName("url")
    val url: String
) {
    /**
     * Извлекает целочисленный идентификатор из URL планеты.
     */
    val id: Int
        get() = url.split("/").last { it.isNotEmpty() }.toInt()
}