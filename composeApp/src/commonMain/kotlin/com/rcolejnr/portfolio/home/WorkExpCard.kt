package com.rcolejnr.portfolio.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rcolejnr.portfolio.core.utils.AppConstants
import com.rcolejnr.portfolio.data.Education
import com.rcolejnr.portfolio.data.Experience
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import portfolio.composeapp.generated.resources.Res
import portfolio.composeapp.generated.resources.education_title
import portfolio.composeapp.generated.resources.work_exp
import portfolio.composeapp.generated.resources.work_exp_title

/** Every job, most recent first (see [AppConstants.getExperience]). */
@Composable
fun WorkExperienceCard(weight: Float) {
    TimelineCard(
        title = stringResource(Res.string.work_exp_title),
        icon = painterResource(Res.drawable.work_exp),
        weight = weight,
    ) {
        AppConstants.getExperience().forEachIndexed { index, job ->
            if (index > 0) EntryDivider()
            ExperienceEntry(job)
        }
    }
}

/** Degrees and certificates (see [AppConstants.getEducation]). */
@Composable
fun EducationCard(weight: Float) {
    TimelineCard(
        title = stringResource(Res.string.education_title),
        icon = rememberVectorPainter(Icons.Outlined.School),
        weight = weight,
    ) {
        AppConstants.getEducation().forEachIndexed { index, education ->
            if (index > 0) EntryDivider()
            EducationEntry(education)
        }
    }
}

@Composable
private fun TimelineCard(
    title: String,
    icon: Painter,
    weight: Float,
    content: @Composable () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(weight).heightIn(min = 180.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = CardDefaults.outlinedCardBorder(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(Modifier.padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = MaterialTheme.colorScheme.onSurface)
                Spacer(Modifier.width(8.dp))
                Text(
                    title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            Spacer(Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
private fun ExperienceEntry(job: Experience) {
    Column {
        Text(
            stringResource(job.period),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.secondary
        )
        Text(
            stringResource(job.role),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            "${job.company} · ${stringResource(job.place)}",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        job.description?.let {
            Spacer(Modifier.height(8.dp))
            Text(
                stringResource(it),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            job.bullets.forEach { ExperienceBullet(stringResource(it)) }
        }
    }
}

@Composable
private fun EducationEntry(education: Education) {
    Column {
        if (education.period.isNotEmpty()) {
            Text(
                education.period,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
        }
        Text(
            stringResource(education.degree),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            stringResource(education.institution),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (education.details.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                education.details.forEach { ExperienceBullet(stringResource(it)) }
            }
        }
    }
}

@Composable
private fun EntryDivider() {
    HorizontalDivider(
        Modifier.padding(vertical = 20.dp),
        color = MaterialTheme.colorScheme.outlineVariant
    )
}

@Composable
fun ExperienceBullet(text: String) {
    Row {
        Text(
            "• ",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
