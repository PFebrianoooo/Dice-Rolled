package com.putrapebrianonurba.dicerolled.views

import android.media.MediaPlayer
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.putrapebrianonurba.dicerolled.viewmodel.DiceViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import com.putrapebrianonurba.dicerolled.views.components.DiceRow
import com.putrapebrianonurba.dicerolled.R

@Composable
fun DiceScreen(diceViewModel: DiceViewModel) {
    val diceUiState by diceViewModel.diceUiState.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.fillMaxHeight(0.5f))

        DiceRow(diceUiState, diceUiState.isPlaying)

        Spacer(modifier = Modifier.height(25.dp))

        // Dice number
        diceUiState.diceNumber?.let {
            Text(
                text = "You rolled: $it",
                fontSize = 16.sp,
                fontWeight = FontWeight.Light
            )
        }

        // Button to rolled dice
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .padding(bottom = 10.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            TextButton(
                onClick = {
                    val mediaPlayer = MediaPlayer.create(context, R.raw.dice_song)
                    mediaPlayer.start()
                    mediaPlayer.setOnCompletionListener { it.release() }

                    diceViewModel.rollDice()
                },
                enabled = !diceUiState.isPlaying,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White,
                )
            ) {
                Text(
                    text = if (diceUiState.isPlaying)  "Rolled".uppercase() else "Roll".uppercase(),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
