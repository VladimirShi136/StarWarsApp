package com.example.starwarsapp.domain.usecases

import com.example.starwarsapp.domain.models.CharacterDomain
import com.example.starwarsapp.domain.models.PlanetDomain
import com.example.starwarsapp.domain.repository.CharacterRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GetCharacterDetailUseCaseTest {

    private lateinit var useCase: GetCharacterDetailUseCase
    private val repository: CharacterRepository = mockk()

    @Before
    fun setup() {
        useCase = GetCharacterDetailUseCase(repository)
    }

    @Test
    fun `invoke should return pair of character and planet`() = runBlocking {
        // Arrange
        val characterId = 1
        val planetId = 10
        val mockCharacter = CharacterDomain(
            id = characterId,
            name = "Luke Skywalker",
            height = "172",
            mass = "77",
            hairColor = "blond",
            skinColor = "fair",
            eyeColor = "blue",
            birthYear = "19BBY",
            gender = "male",
            homeworldUrl = "https://swapi.dev/api/planets/$planetId/",
            homeworldName = "Tatooine",
            filmCount = 5,
            speciesCount = 1
        )
        val mockPlanet = PlanetDomain(
            id = planetId,
            name = "Tatooine",
            climate = "arid",
            terrain = "desert",
            population = "200000"
        )

        coEvery { repository.getCharacterDetail(characterId) } returns mockCharacter
        coEvery { repository.getPlanet(planetId) } returns mockPlanet

        // Act
        val result = useCase(characterId)

        // Assert
        assertEquals(mockCharacter, result.first)
        assertEquals(mockPlanet, result.second)
    }
}
