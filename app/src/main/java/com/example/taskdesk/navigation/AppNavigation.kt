package com.example.taskdesk.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.taskdesk.screen.HelpFeedbackScreen
import com.example.taskdesk.screen.HomeScreen
import com.example.taskdesk.screen.SplashScreen
import com.example.taskdesk.screen.logingScreen.ForgetPasswordScreen
import com.example.taskdesk.screen.logingScreen.LoginScreen
import com.example.taskdesk.screen.logingScreen.SignUpScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Splash"){
        composable(route = "Splash") {
            SplashScreen(navController)
        }
        composable(route = "SignUp") {
            SignUpScreen(navController)
        }
        composable(route = "Home"){
            HomeScreen(navController)
        }
        composable(route = "Login"){
            LoginScreen(navController)
        }
        composable(route = "ForgetPass"){
            ForgetPasswordScreen(navController)
        }
        composable(route = "Feedback"){
            HelpFeedbackScreen()
        }
    }
}