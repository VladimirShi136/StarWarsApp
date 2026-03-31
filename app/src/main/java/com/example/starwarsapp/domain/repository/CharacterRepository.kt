package com.example.starwarsapp.domain.repository

import androidx.paging.PagingData
import com.example.starwarsapp.domain.models.CharacterDomain
import com.example.starwarsapp.domain.models.PlanetDomain
import kotlinx.coroutines.flow.Flow

/**
 * Репозиторий для получения данных о персонажах и планетах вселенной Star Wars.
 */
interface CharacterRepository {
    /**
     * Получение потока данных персонажей с поддержкой пагинации и поиска по имени.
     */
    fun getCharactersPaged(query: String = ""): Flow<PagingData<CharacterDomain>>

    /**
     * Получение детальной информации о персонаже по его идентификатору.
     */
    suspend fun getCharacterDetail(id: Int): CharacterDomain

    /**
     * Получение информации о планете по её идентификатору.
     */
    suspend fun getPlanet(id: Int): PlanetDomain
}