package com.example.simpletaskmanager

import java.io.Serializable

data class Task(
    val id: Long,
    var title: String,
    var description: String,
    var isCompleted: Boolean = false
) : Serializable