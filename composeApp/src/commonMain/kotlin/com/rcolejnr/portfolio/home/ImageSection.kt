package com.rcolejnr.portfolio.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.rcolejnr.portfolio.core.theme.BrandColors
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import portfolio.composeapp.generated.resources.Res
import portfolio.composeapp.generated.resources.photo
import portfolio.composeapp.generated.resources.profile_photo

/** The profile photo in a navy-to-orange frame (the CV's colours). */
@Composable
fun ImageSection(modifier: Modifier) {
    Box(modifier, contentAlignment = Alignment.Center) {
        Box(
            Modifier
                .widthIn(max = 380.dp)
                .aspectRatio(1f)
                .background(
                    Brush.linearGradient(listOf(BrandColors.Navy, BrandColors.Orange)),
                    RoundedCornerShape(40.dp)
                )
                .padding(10.dp)
        ) {
            Image(
                painter = painterResource(Res.drawable.photo),
                contentDescription = stringResource(Res.string.profile_photo),
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(32.dp)),
                contentScale = ContentScale.Crop
            )
        }
    }
}
