package com.rcolejnr.portfolio.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import com.rcolejnr.portfolio.core.theme.BrandColors
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import portfolio.composeapp.generated.resources.Res
import portfolio.composeapp.generated.resources.contact_availability
import portfolio.composeapp.generated.resources.contact_cta
import portfolio.composeapp.generated.resources.email
import portfolio.composeapp.generated.resources.github
import portfolio.composeapp.generated.resources.instagram
import portfolio.composeapp.generated.resources.linkedin
import portfolio.composeapp.generated.resources.telegram

/** The navy contact banner at the bottom of the page (same contacts as the CV). */
@Composable
fun ContactsSection(
    modifier: Modifier
) {
    Box(
        modifier
            .clip(RoundedCornerShape(32.dp))
            .background(Brush.linearGradient(listOf(BrandColors.NavyDeep, BrandColors.Navy)))
    ) {
        FlowRow(
            Modifier.padding(horizontal = 40.dp, vertical = 48.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                    Modifier
                        .width(48.dp)
                        .height(4.dp)
                        .background(BrandColors.Orange, RoundedCornerShape(2.dp))
                )
                Text(
                    stringResource(Res.string.contact_cta),
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White
                )
                Text(
                    stringResource(Res.string.contact_availability),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.75f)
                )
            }
            Row(
                modifier = Modifier.align(Alignment.CenterVertically),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                ContactButton(Res.drawable.email, "Email", "mailto:Ricardo.m.jnr@gmail.com")
                ContactButton(Res.drawable.linkedin, "LinkedIn", "https://linkedin.com/in/rcolejnr")
                ContactButton(Res.drawable.github, "GitHub", "https://github.com/rColeJnr")
                ContactButton(Res.drawable.telegram, "Telegram", "https://t.me/rColeJnr")
                ContactButton(Res.drawable.instagram, "Instagram", "https://instagram.com/rColeJnr")
            }
        }
    }
}

@Composable
private fun ContactButton(icon: DrawableResource, label: String, url: String) {
    val uriHandler = LocalUriHandler.current
    IconButton(onClick = { uriHandler.openUri(url) }) {
        Icon(
            painterResource(icon),
            contentDescription = label,
            tint = Color.White,
            modifier = Modifier.size(28.dp)
        )
    }
}
