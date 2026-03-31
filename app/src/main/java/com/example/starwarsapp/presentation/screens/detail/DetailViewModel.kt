package com.example.starwarsapp.presentation.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsapp.domain.models.CharacterDomain
import com.example.starwarsapp.domain.models.PlanetDomain
import com.example.starwarsapp.domain.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Состояния экрана деталей персонажа.
 */
sealed class DetailState {
    /** Загрузка данных */
    data object Loading : DetailState()
    /** Успешная загрузка с данными персонажа и планеты */
    data class Success(
        val character: CharacterDomain,
        val planet: PlanetDomain
    ) : DetailState()
    /** Ошибка при загрузке данных */
    data class Error(val message: String) : DetailState()
}

/**
 * ViewModel для управления состоянием экрана деталей.
 */
@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: CharacterRepository
) : ViewModel() {

    private val _state = MutableStateFlow<DetailState>(DetailState.Loading)
    /** Поток состояния экрана деталей */
    val state: StateFlow<DetailState> = _state.asStateFlow()

    /**
     * Загружает детальную информацию о персонаже и его родной планете.
     * @param characterId Идентификатор персонажа.
     */
    fun loadCharacterDetail(characterId: Int) {
        viewModelScope.launch {
            _state.update { DetailState.Loading }

            try {
                val character = repository.getCharacterDetail(characterId)
                val planet = repository.getPlanet(character.homeworldId)

                _state.update { DetailState.Success(character, planet) }
            } catch (e: Exception) {
                _state.update { DetailState.Error(e.message ?: "Failed to load details") }
            }
        }
    }
}