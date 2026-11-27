package com.rcolejnr.portfolio.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/** A card with a title and a wrap of skill pills. */
@Composable
fun SkillGridItem(
    title: StringResource,
    items: List<StringResource>,
    weight: Float,
    accent: Accent,
    icon: DrawableResource,
) {
    InfoCard(title = stringResource(title), icon = icon, accent = accent, weight = weight) {
        FlowRow(horizontalArrangement = PillSpacing, verticalArrangement = PillSpacing) {
            items.forEach { item -> Pill(stringResource(item), accent) }
        }
    }
}

/** The common look of the home-screen cards: an icon badge, a title and free content. */
@Composable
fun InfoCard(
    title: String,
    icon: DrawableResource,
    accent: Accent,
    weight: Float,
    content: @Composable () -> Unit,
) {
    val colors = accent.colors()
    Card(
        modifier = Modifier.fillMaxWidth(weight).heightIn(min = 180.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = CardDefaults.outlinedCardBorder(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.Center) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(40.dp).background(colors.container, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(painterResource(icon), null, tint = colors.onContainer, modifier = Modifier.size(22.dp))
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            Spacer(Modifier.height(20.dp))
            content()
        }
    }
}
