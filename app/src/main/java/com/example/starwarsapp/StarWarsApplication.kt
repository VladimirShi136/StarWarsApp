package com.example.starwarsapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Класс приложения, используемый для внедрения зависимостей с использованием Hilt.
 */
@HiltAndroidApp
class StarWarsApplication : Application()