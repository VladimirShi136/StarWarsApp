package com.example.starwarsapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Сущность для хранения ключей удаленной пагинации.
 * Используется [androidx.paging.RemoteMediator] для определения следующей и предыдущей страниц загрузки.
 */
@Entity(tableName = "character_remote_keys")
data class CharacterRemoteKeys(
    /** Идентификатор персонажа, к которому привязаны ключи */
    @PrimaryKey
    val characterId: Int,
    /** Номер предыдущей страницы (null, если страницы нет) */
    val prevPage: Int?,
    /** Номер следующей страницы (null, если страницы нет) */
    val nextPage: Int?,
    /** Время создания записи — используется для проверки актуальности кэша */
    val createdAt: Long = System.currentTimeMillis()
)