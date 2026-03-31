package com.example.starwarsapp.data.api

import com.example.starwarsapp.data.models.CharacterDto
import com.example.starwarsapp.data.models.PeopleResponse
import com.example.starwarsapp.data.models.PlanetDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Интерфейс для взаимодействия с API Star Wars.
 */
interface SwapiApi {
    /**
     * Получение списка персонажей с возможностью пагинации.
     */
    @GET("people/")
    suspend fun getAllPeople(
        @Query("page") page: Int = 1
    ): PeopleResponse

    /**
     * Получение информации о конкретном персонаже по его идентификатору.
     */
    @GET("people/{id}/")
    suspend fun getPerson(
        @Path("id") id: Int
    ): CharacterDto

    /**
     * Получение информации о планете по её идентификатору.
     */
    @GET("planets/{id}/")
    suspend fun getPlanet(
        @Path("id") id: Int
    ): PlanetDto
}