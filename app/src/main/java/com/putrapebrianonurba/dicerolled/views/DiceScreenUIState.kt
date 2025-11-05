package com.putrapebrianonurba.dicerolled.views

import com.putrapebrianonurba.dicerolled.model.Dice

data class DiceScreenUIState(
    val diceOne: Dice? = null,
    val diceTwo: Dice? = null,
    val diceNumber: Int? = null,
    val isPlaying: Boolean = false,
)
