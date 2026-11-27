package com.rcolejnr.portfolio.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import com.rcolejnr.portfolio.core.utils.AppConstants
import com.rcolejnr.portfolio.core.utils.LocalAppLocale
import com.rcolejnr.portfolio.core.utils.customAppLocale
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import portfolio.composeapp.generated.resources.Res
import portfolio.composeapp.generated.resources.about_description
import portfolio.composeapp.generated.resources.about_github
import portfolio.composeapp.generated.resources.about_greeting
import portfolio.composeapp.generated.resources.about_resume
import portfolio.composeapp.generated.resources.about_title
import portfolio.composeapp.generated.resources.github
import portfolio.composeapp.generated.resources.hero_fact_1
import portfolio.composeapp.generated.resources.hero_fact_2
import portfolio.composeapp.generated.resources.hero_fact_3

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun AboutSection(
    modifier: Modifier
) {
    val uriHandler = LocalUriHandler.current
    // The CV in the site's language (Portuguese or English)
    val locale = customAppLocale ?: LocalAppLocale.current
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            stringResource(Res.string.about_greeting),
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            stringResource(Res.string.about_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.secondary,
        )
        Spacer(Modifier.height(24.dp))
        Text(
            stringResource(Res.string.about_description),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(20.dp))
        FlowRow(horizontalArrangement = PillSpacing, verticalArrangement = PillSpacing) {
            Pill(stringResource(Res.string.hero_fact_1), Accent.Primary)
            Pill(stringResource(Res.string.hero_fact_2), Accent.Primary)
            Pill(stringResource(Res.string.hero_fact_3), Accent.Secondary)
        }
        Spacer(Modifier.height(32.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = PillSpacing) {
            Button(
                onClick = { uriHandler.openUri(AppConstants.resumeUrl(locale)) },
                shape = RoundedCornerShape(16.dp),
            ) {
                Icon(Icons.Outlined.Description, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.about_resume))
            }
            OutlinedButton(
                onClick = { uriHandler.openUri("https://github.com/rColeJnr") },
                shape = RoundedCornerShape(16.dp),
            ) {
                Icon(
                    painter = painterResource(Res.drawable.github),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.about_github))
            }
        }
    }
}
