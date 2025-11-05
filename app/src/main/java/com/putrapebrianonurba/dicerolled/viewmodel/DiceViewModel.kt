package com.putrapebrianonurba.dicerolled.viewmodel

import android.media.MediaPlayer
import androidx.compose.runtime.CompositionLocalContext
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.dicerolled.model.Dice
import com.putrapebrianonurba.dicerolled.R
import com.putrapebrianonurba.dicerolled.views.DiceScreenUIState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DiceViewModel: ViewModel() {
    private val _diceUiState = MutableStateFlow(DiceScreenUIState())
    val diceUiState = _diceUiState.asStateFlow()

    val diceOne = listOf(
        Dice(1, R.drawable.dice_1, 1 ),
        Dice(2, R.drawable.dice_2, 2 ),
        Dice(3, R.drawable.dice_3, 3 ),
        Dice(4, R.drawable.dice_4, 4 ),
        Dice(5, R.drawable.dice_5, 5 ),
        Dice(6, R.drawable.dice_6, 6 ),
    )
    val diceTwo = listOf(
        Dice(1, R.drawable.dice_1, 1 ),
        Dice(2, R.drawable.dice_2, 2 ),
        Dice(3, R.drawable.dice_3, 3 ),
        Dice(4, R.drawable.dice_4, 4 ),
        Dice(5, R.drawable.dice_5, 5 ),
        Dice(6, R.drawable.dice_6, 6 ),
    )

    fun rollDice() {
        viewModelScope.launch {
            _diceUiState.update { it.copy(isPlaying = true) }

            val diceOneRolled = diceOne.random()
            val diceTwoRolled = diceTwo.random()

            delay(1000)

            _diceUiState.update { diceResult ->
                diceResult.copy(
                    diceOne = diceOneRolled,
                    diceTwo = diceTwoRolled,
                    diceNumber = diceOneRolled.number + diceTwoRolled.number,
                    isPlaying = false
                )
            }
        }
    }

}