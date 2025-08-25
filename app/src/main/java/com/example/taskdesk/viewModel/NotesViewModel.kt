package com.example.taskdesk.viewModel


import androidx.compose.runtime.Composable
import com.example.taskdesk.model.datatype.Note
import com.example.taskdesk.repository.NotesRepository
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

class NotesViewModel(private val repo: NotesRepository = NotesRepository()): ViewModel() {
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes

    private var listener : ListenerRegistration? = null

    fun observeNotes(userId: String) {
        listener?.remove()
        listener = repo.getNotesRef(userId)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    _notes.value = snapshot.documents.map {
                        Note(
                            id = it.id,
                            title = it.getString("title") ?: "",
                            content = it.getString("content") ?: ""
                        )
                    }
                }
            }
    }

    fun addNote(userId: String, title: String, content: String) {
        viewModelScope.launch {repo.addNote(userId,title,content)}
    }

    fun deleteNote(userId: String, noteId: String) {
        viewModelScope.launch { repo.deleteNote(userId, noteId) }
    }

    override fun onCleared() {
        super.onCleared()
        listener?.remove()
    }

}