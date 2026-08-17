package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R

@Composable
fun NasoLogoBadge(
    modifier: Modifier = Modifier,
    size: Dp = 100.dp,
    cornerRadius: Dp = 24.dp,
    elevation: Dp = 8.dp
) {
    Surface(
        modifier = modifier
            .size(size)
            .shadow(elevation, shape = RoundedCornerShape(cornerRadius), ambientColor = Color(0x1A000000), spotColor = Color(0x1F000000)),
        shape = RoundedCornerShape(cornerRadius),
        color = Color.White
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_naso_logo),
                contentDescription = "NASO Logo",
                modifier = Modifier
                    .size(size * 0.72f)
                    .clip(RoundedCornerShape(cornerRadius * 0.6f)),
                contentScale = ContentScale.Fit
            )
        }
    }
}
