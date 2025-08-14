package com.example.taskdesk.screen.logingScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(){
    Column(modifier = Modifier.padding(30.dp)
        .fillMaxSize()) {
        TopAppBar(title = {
            Text(text = "TaskDesk")
        })
        Column {  }
    }
    Text("SignUp Screen")
}
@Preview
@Composable
