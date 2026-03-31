package com.example.starwarsapp.presentation.screens.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.starwarsapp.domain.models.CharacterDomain
import com.example.starwarsapp.domain.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import javax.inject.Inject

/**
 * ViewModel для экрана списка персонажей.
 * Управляет получением данных через Paging 3 и состоянием поиска.
 */
@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val repository: CharacterRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")

    /** Поток текущего поискового запроса */
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    /**
     * Основной поток данных пагинации персонажей.
     * Реагирует на изменения поискового запроса с debounce 300ms —
     * не отправляет запрос при каждом нажатии клавиши.
     * Данные кэшируются в [viewModelScope] для сохранения состояния при поворотах экрана.
     */
    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val charactersFlow: Flow<PagingData<CharacterDomain>> = _searchQuery
        .debounce(300L)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            repository.getCharactersPaged(query)
        }
        .cachedIn(viewModelScope)

    /**
     * Обновление поискового запроса.
     */
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    /**
     * Очистка текущего поиска.
     */
    fun clearSearch() {
        updateSearchQuery("")
    }
}