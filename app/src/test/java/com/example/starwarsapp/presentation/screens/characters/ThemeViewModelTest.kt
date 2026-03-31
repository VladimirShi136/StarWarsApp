package com.example.starwarsapp.presentation.screens.characters

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class ThemeViewModelTest {

    private lateinit var viewModel: ThemeViewModel

    @Before
    fun setup() {
        viewModel = ThemeViewModel()
    }

    @Test
    fun `initial theme should be light`() {
        assertEquals(false, viewModel.isDarkTheme.value)
    }

    @Test
    fun `updateTheme to true should update isDarkTheme to true`() {
        viewModel.updateTheme(true)
        assertEquals(true, viewModel.isDarkTheme.value)
    }

    @Test
    fun `updateTheme to false should update isDarkTheme to false`() {
        viewModel.updateTheme(true) // first set to true
        viewModel.updateTheme(false) // then back to false
        assertEquals(false, viewModel.isDarkTheme.value)
    }
}
