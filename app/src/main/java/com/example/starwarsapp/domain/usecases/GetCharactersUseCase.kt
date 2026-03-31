package com.example.starwarsapp.domain.usecases

import androidx.paging.PagingData
import com.example.starwarsapp.domain.models.CharacterDomain
import com.example.starwarsapp.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case для получения списка персонажей с поддержкой пагинации.
 */
class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    /**
     * Возвращает поток данных персонажей.
     * @return [Flow] со списком [PagingData], содержащим доменные модели [CharacterDomain].
     */
    operator fun invoke(): Flow<PagingData<CharacterDomain>> {
        return repository.getCharactersPaged()
    }
}