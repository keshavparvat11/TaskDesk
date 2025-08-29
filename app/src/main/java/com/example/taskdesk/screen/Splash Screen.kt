package com.example.taskdesk.screen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.taskdesk.R
import com.example.taskdesk.screen.logingScreen.SignUpScreen
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay


@Composable
 fun SplashScreen(navController: NavController){
    var startAnimation by remember { mutableStateOf(false) }

    // animate scale
    val scale by animateFloatAsState(
        targetValue = if (startAnimation) 1.5f else 0.5f,
        animationSpec = tween(durationMillis = 1200),
        label = ""
    )

    // animate opacity
    val alpha by animateFloatAsState(
        targetValue = if (startAnimation) 1.5f else 0f,
        animationSpec = tween(durationMillis = 1200),
        label = ""
    )

    val transition = rememberInfiniteTransition(label = "")
    val shineOffset = remember { Animatable(-200f) }

    LaunchedEffect(Unit) {
        shineOffset.animateTo(
            targetValue = 600f, // beyond logo height
            animationSpec = tween(durationMillis = 3500)
        )
    }
    // Trigger animation once
    LaunchedEffect(Unit) {
        startAnimation = true
    }


    Box(modifier = Modifier.fillMaxWidth()
        .fillMaxHeight(),
        contentAlignment = Alignment.Center
    ) {
        Box(modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center){
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Image(painter = painterResource(id = R.drawable.logo2),
                    contentDescription = "App Logo",
                    modifier = Modifier
                        .size(250.dp)
                        .drawWithContent {
                            drawContent() // draw logo first
                            // Apply diagonal shining gradient
                            drawRect(
                                brush = Brush.linearGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.White.copy(alpha = 0.6f),
                                        Color.Transparent
                                    ),
                                    start = Offset(0f, shineOffset.value),
                                    end = Offset(size.width, shineOffset.value + size.height)

                                ),
                                blendMode = BlendMode.SrcAtop
                            )
                        })




                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "TaskDesk",
                    fontSize = 36.sp, // big font
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary, // better color
                    modifier = Modifier
                        .padding(bottom = 40.dp)
                        .scale(scale)
                        .graphicsLayer(alpha = alpha)
                )
            }
        }
    }
    LaunchedEffect(Unit) {
        delay(2000)
        val auth = FirebaseAuth.getInstance()
        val currentUser = auth.currentUser

        if (currentUser != null) {

            navController.navigate("Home"){
                popUpTo(0) { inclusive = true }
            }
        } else {

            navController.navigate("SignUp"){
                popUpTo(0) { inclusive = true }
            }
        }

    }
}
