package com.example.taskdesk.viewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

class FeedbackViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()

    fun sendFeedback(feedback: String) {
        viewModelScope.launch {
            val data = hashMapOf(
                "feedback" to feedback,
                "timestamp" to System.currentTimeMillis()
            )
            db.collection("feedback").add(data)
        }
    }
}
