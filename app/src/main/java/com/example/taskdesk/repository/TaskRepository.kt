package com.example.taskdesk.repository

import com.example.taskdesk.model.datatype.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await


class TaskRepository {

    private val database = FirebaseDatabase.getInstance()
    private val userId get() = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"
    private val taskRef = database.getReference(userId)
    suspend fun addTask(task: Task) {
        val newRef = taskRef.push()
        task.id = newRef.key ?: ""
        newRef.setValue(task).await()
    }

    suspend fun updateTask(task: Task) {
        taskRef.child(task.id).setValue(task).await()
    }

    suspend fun deleteTask(taskId: String) {
        taskRef.child(taskId).removeValue().await()
    }
    fun getTasksRef() = database.reference.child("users").child(userId).child("tasks")
    fun getTaskRef() = taskRef
}
