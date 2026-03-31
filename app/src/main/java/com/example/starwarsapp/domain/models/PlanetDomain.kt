package com.example.starwarsapp.domain.models

/**
 * Доменная модель планеты Star Wars.
 */
data class PlanetDomain(
    /** Уникальный идентификатор планеты */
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