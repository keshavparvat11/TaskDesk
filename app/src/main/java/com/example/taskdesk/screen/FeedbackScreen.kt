package com.example.taskdesk.screen


import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import com.example.taskdesk.viewModel.FeedbackViewModel
import androidx.core.net.toUri


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpFeedbackScreen(
    viewModel: FeedbackViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
) {
    val context = LocalContext.current
    var feedbackText by remember { mutableStateOf("") }
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Help & Feedback") },
                colors = TopAppBarDefaults.topAppBarColors(
                    MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // --- FAQs ---
            Text("FAQs", style = MaterialTheme.typography.titleMedium)
            Text("• How to add a note?\nTap '+' in Notes tab.\n")
            Text("• How to add a task?\nTap '+' in Tasks tab.\n")
            Text("• How to reset password?\nUse 'Forgot Password' on login screen.\n")

            // --- Feedback Input ---
            Text("Send Feedback", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = feedbackText,
                onValueChange = { feedbackText = it },
                label = { Text("Your feedback") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    if (feedbackText.isNotBlank()) {
                        viewModel.sendFeedback(feedbackText)
                        feedbackText = ""
                    }
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Submit")
            }

            // --- Contact Support ---
            Text("Contact Us", style = MaterialTheme.typography.titleMedium)
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_SENDTO).apply {
                        data = Uri.parse("mailto:yourmail@example.com")
                        putExtra(Intent.EXTRA_SUBJECT, "TaskDesk Support")
                    }
                    context.startActivity(intent)
                }
            ) {
                Icon(Icons.Default.Email, contentDescription = "Email")
                Spacer(Modifier.width(8.dp))
                Text("Email Support")
            }

            // --- About ---
            Text("About", style = MaterialTheme.typography.titleMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Info, contentDescription = "Info")
                Spacer(Modifier.width(8.dp))
                Text("TaskDesk v1.0\nDeveloped by Keshav Parvat")

            }
            ClickableText(
                    text = AnnotatedString("Connect on LinkedIn"),
            style = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.primary),
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW,
                    "https://www.linkedin.com/in/keshavparvat/".toUri())
                context.startActivity(intent)
            }
            )

        }
    }
}
