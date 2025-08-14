package com.example.movies.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
//poster card yüklenirken animasyon
@Composable
fun ShimmerBox(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val x by transition.animateFloat(
        initialValue = 0f, targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(1300, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "x"
    )
    val brush = remember(x) {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFFEEEEEE),
                Color(0xFFDDDDDD),
                Color(0xFFEEEEEE)
            ),
            start = Offset(x, 0f),
            end = Offset(x + 200f, 200f)
        )
    }
    Box(modifier = modifier.background(brush))
}
