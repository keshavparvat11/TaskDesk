package com.example.taskdesk.model.datatype


data class Task(
    var id: String = "",
    val text: String = "",
    val done: Boolean = false,
    val dueTime: String = "",

)
