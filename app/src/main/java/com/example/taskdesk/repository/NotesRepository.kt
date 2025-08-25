package com.example.taskdesk.repository



import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.sql.Date
import java.text.SimpleDateFormat
import java.util.Locale
import kotlin.text.format

class NotesRepository {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

     fun getNotesRef(userId: String) =
        db.collection("users").document(userId).collection("notes")

    suspend fun addNote(userId: String, title: String, content: String) {
        val uid = auth.currentUser?.uid ?: throw Exception("User not logged in")
        val sdf: SimpleDateFormat = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
        val note = hashMapOf(
            "userId" to userId,
            "title" to title,
            "content" to content,
            "timestamp" to sdf.format(Date(System.currentTimeMillis()))
        )
        getNotesRef(uid).add(note).await()
    }
    suspend fun deleteNote(userId: String, noteId: String) {
        getNotesRef(userId).document(noteId).delete().await()
    }
}
