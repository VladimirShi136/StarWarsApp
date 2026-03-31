package com.example.starwarsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.starwarsapp.presentation.screens.characters.CharactersScreen
import com.example.starwarsapp.presentation.screens.characters.ThemeViewModel
import com.example.starwarsapp.presentation.screens.detail.DetailScreen
import com.example.starwarsapp.presentation.theme.StarWarsAppTheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

/**
 * Главный компонент приложения.
 */
@AndroidEntryPoint // Точка входа для Hilt
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Установка Splash Screen перед super.onCreate
        installSplashScreen()

        super.onCreate(savedInstanceState)
        setContent {
            val themeViewModel: ThemeViewModel = hiltViewModel()
            val isSystemDark = isSystemInDarkTheme()

            // Синхронизируем тему приложения с системной
            LaunchedEffect(isSystemDark) {
                themeViewModel.updateTheme(isSystemDark)
            }

            val isDarkTheme by themeViewModel.isDarkTheme.collectAsStateWithLifecycle()

            // Основная тема приложения
            StarWarsAppTheme(
                darkTheme = isDarkTheme
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    StarWarsNavigation()
                }
            }
        }
    }
}

/**
 * Навигация для приложения.
 */
@Composable
fun StarWarsNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "characters"
    ) {
        composable("characters") {
            CharactersScreen(
                onCharacterClick = { character ->
                    navController.navigate("detail/${character.id}")
                }
            )
        }

        composable("detail/{characterId}") { backStackEntry ->
            val characterId = backStackEntry.arguments?.getString("characterId")?.toIntOrNull()

            if (characterId != null) {
                DetailScreen(
                    characterId = characterId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}