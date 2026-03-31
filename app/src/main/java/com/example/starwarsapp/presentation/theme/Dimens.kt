package com.example.starwarsapp.presentation.theme

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Централизованные константы для отступов, размеров и других измерений
 */
object Dimens {

    // ==================== ОТСТУПЫ (PADDING & MARGIN) ====================

    // Zero
    val zero = 0.dp

    // Extra small (микро-отступы)
    val xs = 2.dp
    val xs4 = 4.dp

    // Small (маленькие отступы)
    val sm = 8.dp
    val sm12 = 12.dp

    // Medium (средние отступы)
    val md = 16.dp
    val md20 = 20.dp
    val md24 = 24.dp

    // Large (большие отступы)
    val lg = 32.dp
    val lg40 = 40.dp
    val lg48 = 48.dp

    // Extra large (очень большие отступы)
    val xl = 56.dp
    val xl64 = 64.dp
    val xl72 = 72.dp

    // Double extra large
    val xxl = 96.dp
    val xxl128 = 128.dp

    // ==================== РАЗМЕРЫ КОМПОНЕНТОВ ====================

    // Card
    val cardCornerRadius = 12.dp
    val cardElevation = 4.dp

    // Button
    val buttonCornerRadius = 8.dp
    val buttonHeight = 48.dp
    val buttonMinWidth = 88.dp

    // Icon
    val iconSmall = 16.dp
    val iconMedium = 24.dp
    val iconLarge = 32.dp
    val iconExtraLarge = 48.dp

    // Image
    val imageSmall = 48.dp
    val imageMedium = 96.dp
    val imageLarge = 160.dp
    val imagePoster = 200.dp

    // Progress Indicator
    val progressIndicatorSmall = 24.dp
    val progressIndicatorMedium = 48.dp
    val progressIndicatorLarge = 96.dp

    // Divider
    val dividerThickness = 1.dp

    // ==================== РАЗМЕРЫ ШРИФТОВ ====================

    // Text sizes
    val textMicro = 10.sp
    val textSmall = 12.sp
    val textBody = 14.sp
    val textBodyLarge = 16.sp
    val textTitle = 18.sp
    val textTitleLarge = 20.sp
    val textHeadline = 24.sp
    val textHeadlineLarge = 32.sp
    val textDisplay = 48.sp

    // Line heights
    val lineHeightTight = 1.2f
    val lineHeightNormal = 1.5f
    val lineHeightLoose = 1.8f

    // Letter spacing
    val letterSpacingNormal = 0.sp
    val letterSpacingWide = 0.5.sp
    val letterSpacingWider = 1.sp
}