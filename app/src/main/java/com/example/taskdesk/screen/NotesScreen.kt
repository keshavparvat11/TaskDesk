package com.example.taskdesk.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.taskdesk.data.component.BannerAdView
//import com.example.taskdesk.data.component.BannerAdView
import com.example.taskdesk.data.component.NoteCard
import com.example.taskdesk.data.component.NoteCardedit
import com.example.taskdesk.viewModel.NotesViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(userId: String, viewModel: NotesViewModel) {
    val notes by viewModel.notes.collectAsState()
    var edit by remember { mutableStateOf(false) }
    var showAddDialog by remember { mutableStateOf(false) }
    var noteTitle by remember { mutableStateOf("") }
    var noteContent by remember { mutableStateOf("") }
    LaunchedEffect(Unit) { viewModel.observeNotes(userId) }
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
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Note")
            }
        }
    ){padding->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(notes) { note ->
                    if (edit){
                        NoteCardedit(
                            note = note,
                            viewModel = viewModel,
                            userId = userId
                        )
                    }else{
                        NoteCard(
                            note = note,
                            viewModel = viewModel,
                            userId = userId
                        )
                    }
                }
            }

        }

    }
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    if (noteTitle.isNotBlank()) {
                        viewModel.addNote(userId, noteTitle, noteContent)
                        noteTitle = ""
                        noteContent = ""
                        showAddDialog = false
                    }
                }) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) { Text("Cancel") }
            },
            title = { Text("New Note") },
            text = {
                Column {
                    OutlinedTextField(
                        value = noteTitle,
                        onValueChange = { noteTitle = it },
                        label = { Text("Title") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = noteContent,
                        onValueChange = { noteContent = it },
                        label = { Text("Content") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        )
    }
}

