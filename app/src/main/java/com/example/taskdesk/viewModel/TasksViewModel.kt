package com.example.taskdesk.viewModel


import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notenest.component.UserPreferences
import com.example.taskdesk.model.datatype.Task
import com.example.taskdesk.repository.TaskRepository
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {

    private val repository = TaskRepository()

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    init {
        repository.getTaskRef().addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<Task>()
                for (child in snapshot.children) {
                    child.getValue(Task::class.java)?.let { list.add(it) }
                }
                _tasks.value = list
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }

    suspend fun addTask(task: Task) {
        repository.addTask(task)
    }

    suspend fun updateTask(task: Task) {
        repository.updateTask(task)
    }

    suspend fun deleteTask(id: String) {
        repository.deleteTask(id)
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun resetTasksIfNeeded(context: Context) {
        viewModelScope.launch {
            val prefs = UserPreferences(context)
            val lastDate = prefs.getLastResetDate()
            val today = java.time.LocalDate.now().toString()

            if (lastDate != today) {
                _tasks.value.forEach {
                    if (it.done) {
                        repository.updateTask(it.copy(done = false))
                    }
                }
                prefs.setLastResetDate(today)
            }
        }
    }

}
