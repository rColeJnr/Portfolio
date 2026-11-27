package com.rcolejnr.portfolio.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** Which theme colours a card or chip uses. */
enum class Accent { Primary, Secondary, Tertiary }

data class AccentColors(val accent: Color, val container: Color, val onContainer: Color)

@Composable
fun Accent.colors(): AccentColors = with(MaterialTheme.colorScheme) {
    when (this@colors) {
        Accent.Primary -> AccentColors(primary, primaryContainer, onPrimaryContainer)
        Accent.Secondary -> AccentColors(secondary, secondaryContainer, onSecondaryContainer)
        Accent.Tertiary -> AccentColors(tertiary, tertiaryContainer, onTertiaryContainer)
    }
}

/** A section heading with a short orange bar underneath, like the headings of the CV. */
@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text,
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
        Box(
            Modifier
                .padding(top = 12.dp)
                .width(56.dp)
                .height(4.dp)
                .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(2.dp))
        )
    }
}

/** A small, non-clickable tag (skills, technologies, facts). */
@Composable
fun Pill(text: String, accent: Accent = Accent.Primary, modifier: Modifier = Modifier) {
    val colors = accent.colors()
    Text(
        text,
        modifier = modifier
            .background(colors.container, RoundedCornerShape(50))
            .padding(horizontal = 14.dp, vertical = 6.dp),
        style = MaterialTheme.typography.labelLarge,
        color = colors.onContainer,
    )
}

val PillSpacing = Arrangement.spacedBy(8.dp)
