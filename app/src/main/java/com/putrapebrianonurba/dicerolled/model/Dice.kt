package com.putrapebrianonurba.dicerolled.model

import androidx.annotation.DrawableRes

data class Dice(
    val id: Int,
    @DrawableRes val icon: Int,
    val number: Int
)