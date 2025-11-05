package com.putrapebrianonurba.dicerolled

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.putrapebrianonurba.dicerolled.utils.DataStoreManager
import com.putrapebrianonurba.dicerolled.viewmodel.DiceViewModel
import com.putrapebrianonurba.dicerolled.views.DiceScreen
import com.putrapebrianonurba.dicerolled.views.OnboardingScreen
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val dataStore = DataStoreManager(this)
        val isOnboardingDone = runBlocking {
            dataStore.isOnboardingDone.first()
        }

        setContent {
            val navController = rememberNavController()
            val startDestination = if (isOnboardingDone) "dice" else "onboarding"

            NavHost(navController, startDestination = startDestination) {
                composable("onboarding") {
                    OnboardingScreen(navController)
                }
                composable("dice") {
                    val diceViewModel: DiceViewModel by viewModels()
                    DiceScreen(diceViewModel)
                }
            }
        }
    }
}