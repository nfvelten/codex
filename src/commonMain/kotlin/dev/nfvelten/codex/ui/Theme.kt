package dev.nfvelten.codex.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ── Yerba Mate — Dark ─────────────────────────────────────────────
private val yerbaMateBackground   = Color(0xFF1C1E13)
private val yerbaMateBackgroundAlt = Color(0xFF282D1C)
private val yerbaMateText         = Color(0xFFDCE0D9)
private val yerbaMateTextMuted    = Color(0xFFA8B09F)
private val yerbaMateAccent       = Color(0xFFA67C52)
private val yerbaMateBlue         = Color(0xFF7EB2D1)
private val yerbaMateGreen        = Color(0xFF8FB339)
private val yerbaMateRed          = Color(0xFFC25D44)
private val yerbaMateUi           = Color(0xFF4F5B4A)

// ── Tererê — Light ────────────────────────────────────────────────
private val terereBackground      = Color(0xFFFBF1C7)
private val terereBackgroundAlt   = Color(0xFFEBDFB0)
private val terereText            = Color(0xFF3C3836)
private val terereTextMuted       = Color(0xFF665C54)
private val terereAccent          = Color(0xFFB57614)
private val terereBlue            = Color(0xFF076678)
private val terereGreen           = Color(0xFF79740E)
private val terereRed             = Color(0xFF9D0006)
private val terereUi              = Color(0xFFDDD2A0)

val YerbaMateColorScheme = darkColorScheme(
    background        = yerbaMateBackground,
    surface           = yerbaMateBackgroundAlt,
    onBackground      = yerbaMateText,
    onSurface         = yerbaMateText,
    primary           = yerbaMateAccent,
    onPrimary         = yerbaMateBackground,
    secondary         = yerbaMateBlue,
    onSecondary       = yerbaMateBackground,
    tertiary          = yerbaMateGreen,
    error             = yerbaMateRed,
    outline           = yerbaMateUi,
    surfaceVariant    = Color(0xFF363C26),
    onSurfaceVariant  = yerbaMateTextMuted,
)

val TerereColorScheme = lightColorScheme(
    background        = terereBackground,
    surface           = terereBackgroundAlt,
    onBackground      = terereText,
    onSurface         = terereText,
    primary           = terereAccent,
    onPrimary         = terereBackground,
    secondary         = terereBlue,
    onSecondary       = terereBackground,
    tertiary          = terereGreen,
    error             = terereRed,
    outline           = terereUi,
    surfaceVariant    = Color(0xFFDDD2A0),
    onSurfaceVariant  = terereTextMuted,
)

@Composable
fun CodexTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) YerbaMateColorScheme else TerereColorScheme,
        content = content,
    )
}
