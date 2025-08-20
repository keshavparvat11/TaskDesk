package com.example.taskdesk.repository



import com.example.taskdesk.model.datatype.Note
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class NotesRepositry {
    private val  db = FirebaseFirestore.getInstance()

    fun getNotesRef(userId: String) = db.collection("users").document(userId).collection("notes")

    suspend fun addNote(userId: String, title: String, content: String, date: String){
        val note = hashMapOf("title" to title, "content" to content,"date" to date)
        getNotesRef(userId).add(note).await()
    }
    suspend fun removeNote()
}
