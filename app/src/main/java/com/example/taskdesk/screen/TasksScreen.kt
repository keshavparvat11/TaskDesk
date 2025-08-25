package com.example.taskdesk.screen


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notenest.component.AddTaskDialog
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit

import androidx.compose.ui.graphics.Color
import com.example.notenest.component.TaskCard
import com.example.notenest.component.TaskCardedit
import com.example.taskdesk.model.datatype.Task
import com.example.taskdesk.viewModel.TaskViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksScreen(taskViewModel: TaskViewModel) {
    var edit by remember { mutableStateOf(false) }
    val tasks by taskViewModel.tasks.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var selectedTask: Task? by remember { mutableStateOf<Task?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = {
                Row {
                    Text("Your To-Do List")
                    Spacer(Modifier.width(180.dp))
                    Icon(imageVector = if (!edit ) Icons.Default.Edit else Icons.Default.Check, contentDescription =  "edit",
                        modifier = Modifier.clickable(onClick = {edit = !edit}))

                }
            })
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    selectedTask = null
                    showDialog = true
                },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Task", tint = Color.White)
            }
        }
    ) { padding ->
        if (tasks.isEmpty()) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                Text("No tasks yet. Tap + to add!", color = Color.Gray)
            }
        } else {
            LazyColumn(
                contentPadding = padding,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                items(tasks) { task ->

                    if (edit) {
                        TaskCardedit(
                            task = task,
                            onToggle = {
                                CoroutineScope(Dispatchers.IO).launch {
                                    taskViewModel.updateTask(task.copy(done = !task.done))
                                }
                            },
                            onEdit = {
                                selectedTask = task
                                showDialog = true
                            },
                            onDelete = {
                                CoroutineScope(Dispatchers.IO).launch {
                                    taskViewModel.deleteTask(task.id)
                                }
                            }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    } else {
                        TaskCard(
                            task = task,
                            onToggle = {
                                CoroutineScope(Dispatchers.IO).launch {
                                    taskViewModel.updateTask(task.copy(done = !task.done))
                                }
                            },
                            onEdit = {
                                selectedTask = task
                                showDialog = true
                            },
                            onDelete = {
                                CoroutineScope(Dispatchers.IO).launch {
                                    taskViewModel.deleteTask(task.id)
                                }
                            }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
        }

        if (showDialog) {
            AddTaskDialog(
                initialTask = selectedTask,
                onDismiss = { showDialog = false },
                onSave = { task ->
                    CoroutineScope(Dispatchers.IO).launch {
                        if (task.id.isBlank()) taskViewModel.addTask(task)
                        else taskViewModel.updateTask(task)
                    }
                }
            )
        }
    }
}

