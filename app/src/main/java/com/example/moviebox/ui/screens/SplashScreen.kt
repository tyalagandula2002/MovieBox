
package com.example.moviebox.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.moviebox.ui.theme.MovieBoxTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {

    // Check whether Android Studio Preview is running
    val isPreview = LocalInspectionMode.current

    // Animation values
    val alpha = remember(isPreview) {
        Animatable(
            if (isPreview) 1f else 0f
        )
    }

    val scale = remember(isPreview) {
        Animatable(
            if (isPreview) 1f else 0.5f
        )
    }

    // Run animation only in the actual application
    LaunchedEffect(isPreview) {

        if (!isPreview) {

            launch {
                alpha.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = 2000
                    )
                )
            }

            scale.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = 2000
                )
            )

            // Keep title visible for another second
            delay(1000L)

            // Navigate to the next screen
            onSplashFinished()
        }
    }

    // Golden background gradient
    val goldenGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFD700),
            Color(0xFFFFB300),
            Color(0xFFB8860B)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(goldenGradient),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = "MovieBox",
            fontSize = 48.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            modifier = Modifier.graphicsLayer {
                this.alpha = alpha.value
                scaleX = scale.value
                scaleY = scale.value
            }
        )
    }
}

// ----------------------------------------
// JETPACK COMPOSE PREVIEW
// ----------------------------------------

@Preview(
    name = "MovieBox Splash Screen",
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun SplashScreenPreview() {

    MovieBoxTheme {

        SplashScreen(
            onSplashFinished = {}
        )
    }
}
