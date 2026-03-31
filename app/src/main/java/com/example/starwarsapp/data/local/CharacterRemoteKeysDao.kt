package com.example.starwarsapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

/**
 * DAO для управления ключами пагинации персонажей.
 * Используется в Paging 3 RemoteMediator для отслеживания текущей и следующей страниц.
 */
@Dao
interface CharacterRemoteKeysDao {
    /**
     * Сохранение ключей пагинации для списка персонажей.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(remoteKeys: List<CharacterRemoteKeys>)

    /**
     * Получение ключей пагинации для конкретного персонажа.
     */
    @Query("SELECT * FROM character_remote_keys WHERE characterId = :characterId")
    suspend fun getRemoteKeysForCharacter(characterId: Int): CharacterRemoteKeys?

    /**
     * Получение времени создания последней записи.
     * Используется в RemoteMediator для проверки актуальности кэша.
     */
    @Query("SELECT createdAt FROM character_remote_keys ORDER BY createdAt DESC LIMIT 1")
    suspend fun getCreationTime(): Long?

    /**
     * Удаление всех ключей пагинации (например, при обновлении данных).
     */
    @Query("DELETE FROM character_remote_keys")
    suspend fun clearRemoteKeys()
}