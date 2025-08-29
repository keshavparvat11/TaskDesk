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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import com.example.taskdesk.data.component.BannerAdView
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
                title = { Text(
                    text = "TaskDesk",
                    fontSize = 22.sp,               // larger title
                    fontWeight = FontWeight.Bold,    // bold title
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                ) },
                colors = TopAppBarDefaults.topAppBarColors(
                    MaterialTheme.colorScheme.primary
                ),
                actions = {
                    IconButton(onClick = { more = !more }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }


                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.95f)
                .padding(padding)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 },
                        modifier = Modifier.padding(vertical = 12.dp)) {
                    Text("Notes",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold)
                }
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 },
                    modifier = Modifier.padding(vertical = 12.dp)) {
                    Text(text = "Task",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold)
                }
            }

            if (selectedTab == 0) {
                NotesScreen(userId, notesViewModel)
            } else {
                TasksScreen(tasksViewModel)
            }

        }
        Box(modifier = Modifier.fillMaxSize().padding(bottom = 5.dp),
            contentAlignment = Alignment.BottomCenter) {

            BannerAdView()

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

