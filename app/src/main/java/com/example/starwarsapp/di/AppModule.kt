package com.example.starwarsapp.di

import android.content.Context
import androidx.room.Room
import com.example.starwarsapp.data.api.SwapiApi
import com.example.starwarsapp.data.local.AppDatabase
import com.example.starwarsapp.data.local.CharacterDao
import com.example.starwarsapp.data.local.PlanetDao
import com.example.starwarsapp.data.repository.CharacterRemoteMediator
import com.example.starwarsapp.data.repository.CharacterRepositoryImpl
import com.example.starwarsapp.domain.repository.CharacterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

/**
 * Модуль Hilt для предоставления зависимостей на уровне всего приложения.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    private const val BASE_URL = "https://swapi.dev/api/"

    /**
     * Предоставляет настроенный экземпляр OkHttpClient с логированием.
     */
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()
    }

    /**
     * Предоставляет экземпляр Retrofit для сетевых запросов.
     */
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    /**
     * Предоставляет интерфейс SwapiApi для работы со Star Wars API.
     */
    @Provides
    @Singleton
    fun provideSwapiApi(retrofit: Retrofit): SwapiApi {
        return retrofit.create(SwapiApi::class.java)
    }

    /**
     * Предоставляет экземпляр базы данных Room.
     */
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "starwars_db"
            ).fallbackToDestructiveMigration(false).build()
    }

    /**
     * Предоставляет DAO для работы с персонажами.
     */
    @Provides
    @Singleton
    fun provideCharacterDao(db: AppDatabase) = db.characterDao()

    /**
     * Предоставляет DAO для работы с планетами.
     */
    @Provides
    @Singleton
    fun providePlanetDao(db: AppDatabase) = db.planetDao()

    /**
     * Предоставляет RemoteMediator для управления пагинацией и кэшированием.
     */
    @Provides
    @Singleton
    fun provideCharacterRemoteMediator(api: SwapiApi, db: AppDatabase): CharacterRemoteMediator {
        return CharacterRemoteMediator(api, db)
    }

    /**
     * Предоставляет реализацию репозитория персонажей.
     */
    @Provides
    @Singleton
    fun provideCharacterRepository(
        api: SwapiApi,
        characterDao: CharacterDao,
        planetDao: PlanetDao,
        remoteMediator: CharacterRemoteMediator
    ): CharacterRepository {
        return CharacterRepositoryImpl(api, characterDao, planetDao, remoteMediator)
    }
}