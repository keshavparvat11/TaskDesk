package com.example.taskdesk.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.taskdesk.screen.logingScreen.SignUpScreen
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay


@Composable
 fun SplashScreen(navController: NavController){
    Box(modifier = Modifier.fillMaxWidth()
        .fillMaxHeight(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "TaskDesk")
    }
    LaunchedEffect(Unit) {
        delay(2000)
        val auth = FirebaseAuth.getInstance()
        val currentUser = auth.currentUser

        if (currentUser != null) {

            navController.navigate("Home")
        } else {

            navController.navigate("SignUp")
        }

    }
}