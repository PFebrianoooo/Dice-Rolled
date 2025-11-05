package com.putrapebrianonurba.dicerolled.views.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.putrapebrianonurba.dicerolled.views.DiceScreenUIState
import com.putrapebrianonurba.dicerolled.R

@Composable
fun DiceRow(diceUiState: DiceScreenUIState, isPlaying: Boolean) {
    val rotation = remember { Animatable(0f) }
    val scale = remember { Animatable(1f) }

    LaunchedEffect(isPlaying) {
        if (isPlaying) {
            repeat(6) {
                rotation.animateTo(
                    targetValue = rotation.value + 360f,
                    animationSpec = tween(durationMillis = 150, easing = LinearEasing)
                )
                scale.animateTo(1.2f, tween(75))
                scale.animateTo(1f, tween(75))
            }
        } else {
            rotation.snapTo(0f)
            scale.snapTo(1f)
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        DiceImage(
            iconRes = diceUiState.diceOne?.icon ?: R.drawable.dice_1,
            rotation = rotation.value,
            scale = scale.value
        )

        DiceImage(
            iconRes = diceUiState.diceTwo?.icon ?: R.drawable.dice_1,
            rotation = rotation.value,
            scale = scale.value
        )
    }
}

@Composable
fun DiceImage(iconRes: Int, rotation: Float, scale: Float) {
    Image(
        painter = painterResource(iconRes),
        contentDescription = "dice",
        modifier = Modifier
            .size(120.dp)
            .graphicsLayer(
                rotationZ = rotation,
                scaleX = scale,
                scaleY = scale
            )
    )
}
