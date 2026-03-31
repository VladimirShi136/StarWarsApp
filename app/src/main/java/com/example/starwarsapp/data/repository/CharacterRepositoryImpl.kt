package com.example.starwarsapp.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.starwarsapp.data.api.SwapiApi
import com.example.starwarsapp.data.local.CharacterDao
import com.example.starwarsapp.data.local.CharacterEntity
import com.example.starwarsapp.data.local.PlanetDao
import com.example.starwarsapp.data.local.PlanetEntity
import com.example.starwarsapp.domain.models.CharacterDomain
import com.example.starwarsapp.domain.models.PlanetDomain
import com.example.starwarsapp.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Реализация репозитория персонажей Star Wars.
 * Использует [CharacterRemoteMediator] для обеспечения работы в режиме Offline-first.
 */
@Singleton
class CharacterRepositoryImpl @Inject constructor(
    private val api: SwapiApi,
    private val characterDao: CharacterDao,
    private val planetDao: PlanetDao,
    private val remoteMediator: CharacterRemoteMediator
) : CharacterRepository {

    /**
     * Возвращает поток данных персонажей, используя Pager и RemoteMediator.
     * Данные автоматически кэшируются в локальной БД.
     */
    @OptIn(ExperimentalPagingApi::class)
    override fun getCharactersPaged(query: String): Flow<PagingData<CharacterDomain>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                prefetchDistance = 3,
                enablePlaceholders = false,
                initialLoadSize = 10,
                jumpThreshold = 30
            ),
            // При поиске отключаем RemoteMediator — данные берём только из локальной БД
            remoteMediator = if (query.isBlank()) remoteMediator else null,
            pagingSourceFactory = { if (query.isBlank()) characterDao.getAllCharacters() else characterDao.searchCharacters(query) }
        ).flow.map { pagingData ->
            pagingData.map { it.toDomain() }
        }
    }

    /**
     * Получает детальную информацию о персонаже. Сначала пытается загрузить из сети
     * и обновить кэш, при ошибке — возвращает данные из кэша.
     */
    override suspend fun getCharacterDetail(id: Int): CharacterDomain {
        val cached = characterDao.getCharacterById(id)

        return try {
            val character = api.getPerson(id)
            val planetId = character.homeworld.split("/").last { it.isNotEmpty() }.toInt()

            val planetDomain = try {
                getPlanet(id = planetId)
            } catch (_: Exception) {
                null
            }

            val entity = CharacterEntity(
                id = character.id,
                name = character.name,
                height = character.height,
                mass = character.mass,
                hairColor = character.hairColor,
                skinColor = character.skinColor,
                eyeColor = character.eyeColor,
                birthYear = character.birthYear,
                gender = character.gender,
                homeworldUrl = character.homeworld,
                homeworldName = planetDomain?.name ?: cached?.homeworldName ?: "Unknown",
                films = character.films.joinToString(","),
                species = character.species.joinToString(",")
            )
            characterDao.insert(entity)
            entity.toDomain()
        } catch (e: Exception) {
            cached?.toDomain() ?: throw e
        }
    }

    /**
     * Получает информацию о планете. Кэширует результат в локальной БД.
     */
    override suspend fun getPlanet(id: Int): PlanetDomain {
        val cachedPlanet = planetDao.getPlanetById(id)

        return try {
            val planetDto = api.getPlanet(id)
            val entity = PlanetEntity(
                id = planetDto.id,
                name = planetDto.name,
                climate = planetDto.climate,
                terrain = planetDto.terrain,
                population = planetDto.population
            )
            planetDao.insert(entity)
            entity.toDomain()
        } catch (_: Exception) {
            cachedPlanet?.toDomain() ?: PlanetDomain(
                id = id,
                name = "Unknown",
                climate = "Unknown",
                terrain = "Unknown",
                population = "Unknown"
            )
        }
    }
}

/**
 * Расширение для преобразования сущности БД в доменную модель персонажа.
 */
fun CharacterEntity.toDomain(): CharacterDomain {
    return CharacterDomain(
        id = id,
        name = name,
        height = height,
        mass = mass,
        hairColor = hairColor,
        skinColor = skinColor,
        eyeColor = eyeColor,
        birthYear = birthYear,
        gender = gender,
        homeworldUrl = homeworldUrl,
        homeworldName = homeworldName,
        filmCount = films.split(",").count { it.isNotEmpty() },
        speciesCount = species.split(",").count { it.isNotEmpty() }
    )
}

/**
 * Расширение для преобразования сущности БД в доменную модель планеты.
 */
fun PlanetEntity.toDomain(): PlanetDomain {
    return PlanetDomain(
        id = id,
        name = name,
        climate = climate,
        terrain = terrain,
        population = population
    )
}