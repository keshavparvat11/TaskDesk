package com.example.taskdesk.screen


import android.R
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.example.taskdesk.viewModel.NotesViewModel
import com.example.taskdesk.viewModel.TaskViewModel
import com.google.firebase.auth.FirebaseAuth
import java.nio.file.WatchEvent

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()
    val user = auth.currentUser ?: return
    val userId = user.uid

    val notesViewModel = remember { NotesViewModel() }
    val tasksViewModel = remember { TaskViewModel() }

    var selectedTab by remember { mutableStateOf(0) }
    var more by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TaskDesk ") },
                colors = TopAppBarDefaults.topAppBarColors(
                    MaterialTheme.colorScheme.primary
                ),
                actions = {
                    Icon(
                        imageVector = Icons.Default.MoreVert, contentDescription = "More",
                        modifier = Modifier.clickable(onClick = {
                            more = !more
                        })
                    )


//                    TextButton(onClick = {
//                        auth.signOut()
//                        navController.navigate("Login") {
//                            popUpTo("Home") { inclusive = true }
//                        }
//                    }) { Text("Logout", color = Color.White) }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) {
                    Text("Notes")
                }
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) {
                    Text("To-Do")
                }
            }

            if (selectedTab == 0) {
                NotesScreen(userId, notesViewModel)
            } else {
                TasksScreen(tasksViewModel)
            }
        }


    }
    if (more) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = { more = false })
                .padding(top = 50.dp, end = 8.dp),
            contentAlignment = Alignment.TopEnd
        ) {
            Card(
                modifier = Modifier
                    .width(110.dp),
                colors = CardDefaults.cardColors(Color.Gray)
            ) {
                TextButton(onClick = {
                    auth.signOut()
                    navController.navigate("Login") {
                        popUpTo("Home") { inclusive = true }
                    }
                }) { Text("Logout", color = Color.White) }

                TextButton(onClick = {
                    navController.navigate("Feedback")
                }) { Text("Help and Feedback", color = Color.White) }

            }
        }
    }
}

