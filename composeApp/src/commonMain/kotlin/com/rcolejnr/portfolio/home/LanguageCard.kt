package com.rcolejnr.portfolio.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import portfolio.composeapp.generated.resources.Res
import portfolio.composeapp.generated.resources.lang_english
import portfolio.composeapp.generated.resources.lang_level_advanced
import portfolio.composeapp.generated.resources.lang_level_fluent
import portfolio.composeapp.generated.resources.lang_level_native
import portfolio.composeapp.generated.resources.lang_portuguese
import portfolio.composeapp.generated.resources.lang_russian
import portfolio.composeapp.generated.resources.languages
import portfolio.composeapp.generated.resources.languages_title

@Composable
fun LanguageCard(weight: Float) {
    InfoCard(
        title = stringResource(Res.string.languages_title),
        icon = Res.drawable.languages,
        accent = Accent.Tertiary,
        weight = weight,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            LanguageItem(Res.string.lang_portuguese, Res.string.lang_level_native)
            LanguageItem(Res.string.lang_english, Res.string.lang_level_fluent)
            LanguageItem(Res.string.lang_russian, Res.string.lang_level_advanced)
        }
    }
}

@Composable
fun LanguageItem(language: StringResource, level: StringResource) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            stringResource(language),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Pill(stringResource(level), Accent.Tertiary)
    }
}
