package com.jamybailly.phosphor.showcase

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Neutral greys that match the app icon (#16161A), instead of Material's default purple and tinted surfaces.
private val Ink = Color(0xFF16161A)
private val Paper = Color(0xFFFFFFFF)

internal val LightColors: ColorScheme =
    lightColorScheme(
        primary = Ink,
        onPrimary = Paper,
        primaryContainer = Color(0xFFE6E6E9),
        onPrimaryContainer = Ink,
        secondary = Color(0xFF4A4A52),
        onSecondary = Paper,
        secondaryContainer = Color(0xFFE6E6E9),
        onSecondaryContainer = Ink,
        tertiary = Color(0xFF4A4A52),
        background = Paper,
        onBackground = Ink,
        surface = Paper,
        onSurface = Ink,
        surfaceVariant = Color(0xFFF1F1F3),
        onSurfaceVariant = Color(0xFF55555E),
        surfaceTint = Color.Transparent,
        surfaceContainerLowest = Paper,
        surfaceContainerLow = Color(0xFFF7F7F8),
        surfaceContainer = Color(0xFFF1F1F3),
        surfaceContainerHigh = Color(0xFFEBEBEE),
        surfaceContainerHighest = Color(0xFFE6E6E9),
        inverseSurface = Ink,
        inverseOnSurface = Paper,
        outline = Color(0xFF8E8E96),
        outlineVariant = Color(0xFFD4D4D9),
    )

internal val DarkColors: ColorScheme =
    darkColorScheme(
        primary = Color(0xFFF2F2F4),
        onPrimary = Ink,
        primaryContainer = Color(0xFF34343B),
        onPrimaryContainer = Color(0xFFF2F2F4),
        secondary = Color(0xFFC4C4CC),
        onSecondary = Ink,
        secondaryContainer = Color(0xFF34343B),
        onSecondaryContainer = Color(0xFFF2F2F4),
        tertiary = Color(0xFFC4C4CC),
        background = Ink,
        onBackground = Color(0xFFF2F2F4),
        surface = Ink,
        onSurface = Color(0xFFF2F2F4),
        surfaceVariant = Color(0xFF26262C),
        onSurfaceVariant = Color(0xFFB4B4BC),
        surfaceTint = Color.Transparent,
        surfaceContainerLowest = Color(0xFF101013),
        surfaceContainerLow = Color(0xFF1C1C21),
        surfaceContainer = Color(0xFF202026),
        surfaceContainerHigh = Color(0xFF2A2A31),
        surfaceContainerHighest = Color(0xFF34343B),
        inverseSurface = Color(0xFFF2F2F4),
        inverseOnSurface = Ink,
        outline = Color(0xFF6E6E78),
        outlineVariant = Color(0xFF3A3A42),
    )
