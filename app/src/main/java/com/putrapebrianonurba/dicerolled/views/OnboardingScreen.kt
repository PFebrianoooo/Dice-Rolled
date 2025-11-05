package com.putrapebrianonurba.dicerolled.views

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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.putrapebrianonurba.dicerolled.utils.DataStoreManager
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .systemBarsPadding()
    ) {
        Spacer(modifier = Modifier.fillMaxHeight(0.65f))

        Text(
            text = "Dice".uppercase(),
            fontSize = 45.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(start = 20.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "A minimalistic roll dice app",
            fontSize = 20.sp,
            color = Color.White,
            fontWeight = FontWeight.Light,
            modifier = Modifier
                .padding(start = 20.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxHeight()
                .padding(bottom = 10.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            TextButton(
                onClick = {
                    scope.launch {
                        // Datastore Prefs
                        val dataStore = DataStoreManager(context)
                        dataStore.setOnboardingDone(true)

                        // For Navigation
                        navController.navigate("dice") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black,
                )
            ) {
                Text(
                    text ="Get Started".uppercase(),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}