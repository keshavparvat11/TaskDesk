package com.example.taskdesk.screen


import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.taskdesk.viewModel.NotesViewModel
import com.example.taskdesk.viewModel.TaskViewModel
import com.google.firebase.auth.FirebaseAuth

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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TaskDesk ") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF00838F)),
                actions = {
                    TextButton(onClick = {
                        auth.signOut()
                        navController.navigate("Login") {
                            popUpTo("Home") { inclusive = true }
                        }
                    }) { Text("Logout", color = Color.White) }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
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
}

