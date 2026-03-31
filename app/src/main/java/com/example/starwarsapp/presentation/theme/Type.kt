package com.example.starwarsapp.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = Dimens.textDisplay,
        lineHeight = Dimens.textDisplay * Dimens.lineHeightTight,
        letterSpacing = Dimens.letterSpacingNormal
    ),
    displayMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = Dimens.textHeadlineLarge,
        lineHeight = Dimens.textHeadlineLarge * Dimens.lineHeightTight,
        letterSpacing = Dimens.letterSpacingNormal
    ),
    displaySmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = Dimens.textHeadline,
        lineHeight = Dimens.textHeadline * Dimens.lineHeightTight,
        letterSpacing = Dimens.letterSpacingNormal
    ),
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = Dimens.textTitleLarge,
        lineHeight = Dimens.textTitleLarge * Dimens.lineHeightNormal,
        letterSpacing = Dimens.letterSpacingNormal
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = Dimens.textTitle,
        lineHeight = Dimens.textTitle * Dimens.lineHeightNormal,
        letterSpacing = Dimens.letterSpacingNormal
    ),
    headlineSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = Dimens.textBodyLarge,
        lineHeight = Dimens.textBodyLarge * Dimens.lineHeightNormal,
        letterSpacing = Dimens.letterSpacingNormal
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = Dimens.textBodyLarge,
        lineHeight = Dimens.textBodyLarge * Dimens.lineHeightNormal,
        letterSpacing = Dimens.letterSpacingWide
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = Dimens.textBody,
        lineHeight = Dimens.textBody * Dimens.lineHeightNormal,
        letterSpacing = Dimens.letterSpacingWide
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = Dimens.textSmall,
        lineHeight = Dimens.textSmall * Dimens.lineHeightNormal,
        letterSpacing = Dimens.letterSpacingWide
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = Dimens.textTitle,
        lineHeight = Dimens.textTitle * Dimens.lineHeightTight,
        letterSpacing = Dimens.letterSpacingNormal
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = Dimens.textBodyLarge,
        lineHeight = Dimens.textBodyLarge * Dimens.lineHeightTight,
        letterSpacing = Dimens.letterSpacingNormal
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = Dimens.textBody,
        lineHeight = Dimens.textBody * Dimens.lineHeightTight,
        letterSpacing = Dimens.letterSpacingNormal
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = Dimens.textBody,
        lineHeight = Dimens.textBody * Dimens.lineHeightNormal,
        letterSpacing = Dimens.letterSpacingWide
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = Dimens.textSmall,
        lineHeight = Dimens.textSmall * Dimens.lineHeightNormal,
        letterSpacing = Dimens.letterSpacingWide
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = Dimens.textMicro,
        lineHeight = Dimens.textMicro * Dimens.lineHeightNormal,
        letterSpacing = Dimens.letterSpacingWide
    )
)