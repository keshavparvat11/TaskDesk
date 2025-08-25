package com.example.taskdesk.model.datatype

import org.checkerframework.checker.units.qual.Current
import java.sql.Date
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Locale

data class Note(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val sdf: SimpleDateFormat = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()),
    val timestamp: String =  sdf.format(Date(System.currentTimeMillis()))
)
