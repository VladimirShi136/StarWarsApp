package com.example.starwarsapp.presentation.screens.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.starwarsapp.presentation.components.InfoCard
import com.example.starwarsapp.presentation.theme.Dimens

/**
 * Экран детальной информации о персонаже.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    characterId: Int,
    onNavigateBack: () -> Unit,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(characterId) {
        viewModel.loadCharacterDetail(characterId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    when (state) {
                        is DetailState.Success -> Text((state as DetailState.Success).character.name)
                        else -> Text("Character Details")
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                    navigationIconContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (state) {
                is DetailState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is DetailState.Success -> {
                    val successState = state as DetailState.Success
                    val character = successState.character
                    val planet = successState.planet

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(Dimens.md),
                        verticalArrangement = Arrangement.spacedBy(Dimens.md)
                    ) {
                        InfoCard(
                            title = "Personal Information",
                            items = listOf(
                                "Height" to character.height,
                                "Mass" to character.mass,
                                "Hair Color" to character.hairColor,
                                "Skin Color" to character.skinColor,
                                "Eye Color" to character.eyeColor,
                                "Birth Year" to character.birthYear,
                                "Gender" to character.gender
                            )
                        )

                        InfoCard(
                            title = "Homeworld",
                            items = listOf(
                                "Name" to planet.name,
                                "Climate" to planet.climate.ifEmpty { "Unknown" },
                                "Terrain" to planet.terrain.ifEmpty { "Unknown" },
                                "Population" to planet.population.ifEmpty { "Unknown" }
                            )
                        )

                        InfoCard(
                            title = "Additional Info",
                            items = listOf(
                                "Number of Films" to character.filmCount.toString(),
                                "Number of Species" to character.speciesCount.toString()
                            )
                        )
                    }
                }
                is DetailState.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = (state as DetailState.Error).message,
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(Dimens.md))
                        Button(onClick = { viewModel.loadCharacterDetail(characterId) }) {
                            Text("Retry")
                        }
                    }
                }
            }
        }
    }
}