package com.example.starwarsapp.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.starwarsapp.data.api.SwapiApi
import com.example.starwarsapp.data.local.AppDatabase
import com.example.starwarsapp.data.local.CharacterEntity
import com.example.starwarsapp.data.local.CharacterRemoteKeys
import java.util.concurrent.TimeUnit
import javax.inject.Inject

/**
 * Медиатор для реализации Offline-first пагинации персонажей.
 * Синхронизирует данные между сетевым API (SWAPI) и локальной базой данных (Room).
 */
@OptIn(ExperimentalPagingApi::class)
class CharacterRemoteMediator @Inject constructor(
    private val api: SwapiApi,
    private val db: AppDatabase
) : RemoteMediator<Int, CharacterEntity>() {

    private val characterDao = db.characterDao()
    private val remoteKeysDao = db.characterRemoteKeysDao()

    /**
     * Пропускает сетевой REFRESH если кэш свежий (не старше 1 часа).
     * Это предотвращает прыжок списка при каждом запуске приложения.
     */
    override suspend fun initialize(): InitializeAction {
        val cacheTimeout = TimeUnit.HOURS.toMillis(1)
        val lastUpdated = remoteKeysDao.getCreationTime() ?: 0L
        return if (System.currentTimeMillis() - lastUpdated < cacheTimeout) {
            InitializeAction.SKIP_INITIAL_REFRESH
        } else {
            InitializeAction.LAUNCH_INITIAL_REFRESH
        }
    }

    /**
     * Основной метод загрузки данных. Вызывается Paging 3 при необходимости подгрузки страниц.
     */
    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, CharacterEntity>
    ): MediatorResult {
        return try {
            // Определение страницы загрузки
            val page = when (loadType) {
                LoadType.REFRESH -> 1
                LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
                LoadType.APPEND -> {
                    val remoteKeys = getRemoteKeysForLastItem(state)
                    val nextPage = remoteKeys?.nextPage
                        ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                    nextPage
                }
            }

            // Запрос к API
            val response = api.getAllPeople(page)
            val endOfPaginationReached = response.next == null

            // Сохранение данных в БД в рамках одной транзакции
            db.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    characterDao.clearAll()
                    remoteKeysDao.clearRemoteKeys()
                }

                val prevPage = if (page == 1) null else page - 1
                val nextPage = if (endOfPaginationReached) null else page + 1

                val entities = response.results.map { dto ->
                    CharacterEntity(
                        id = dto.id,
                        name = dto.name,
                        height = dto.height,
                        mass = dto.mass,
                        hairColor = dto.hairColor,
                        skinColor = dto.skinColor,
                        eyeColor = dto.eyeColor,
                        birthYear = dto.birthYear,
                        gender = dto.gender,
                        homeworldUrl = dto.homeworld,
                        films = dto.films.joinToString(","),
                        species = dto.species.joinToString(",")
                    )
                }

                val keys = response.results.map {
                    CharacterRemoteKeys(
                        characterId = it.id,
                        prevPage = prevPage,
                        nextPage = nextPage
                    )
                }

                characterDao.insertAll(entities)
                remoteKeysDao.insertAll(keys)
            }

            MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        } catch (e: Exception) {
            MediatorResult.Error(e)
        }
    }

    /**
     * Получение ключей пагинации для последнего элемента в текущем состоянии PagingState.
     */
    private suspend fun getRemoteKeysForLastItem(state: PagingState<Int, CharacterEntity>): CharacterRemoteKeys? {
        return state.pages.lastOrNull { it.data.isNotEmpty() }?.data?.lastOrNull()
            ?.let { character ->
                remoteKeysDao.getRemoteKeysForCharacter(character.id)
            }
    }
}