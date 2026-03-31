package com.example.starwarsapp.domain.usecases

import com.example.starwarsapp.domain.models.CharacterDomain
import com.example.starwarsapp.domain.models.PlanetDomain
import com.example.starwarsapp.domain.repository.CharacterRepository
import javax.inject.Inject

/**
 * Сценарий использования для получения детальной информации о персонаже и его родной планете.
 */
class GetCharacterDetailUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    /**
     * Выполняет загрузку данных персонажа и планеты.
     * @param characterId Идентификатор персонажа.
     * @return Пара из доменной модели персонажа и его планеты.
     */
    suspend operator fun invoke(characterId: Int): Pair<CharacterDomain, PlanetDomain> {
        val character = repository.getCharacterDetail(characterId)
        val planet = repository.getPlanet(character.homeworldId)
        return Pair(character, planet)
    }
}