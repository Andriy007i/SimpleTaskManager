package com.example.simpletaskmanager

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TaskViewModel : ViewModel() {

    private val _tasks = MutableLiveData<List<Task>>(emptyList())
    val tasks: LiveData<List<Task>> = _tasks

    private var currentId = 1L

    fun addTask(title: String, description: String) {
        val currentList = _tasks.value.orEmpty().toMutableList()
        currentList.add(Task(id = currentId++, title = title, description = description))
        _tasks.value = currentList
    }

    fun deleteTask(taskId: Long) {
        val currentList = _tasks.value.orEmpty().toMutableList()
        currentList.removeAll { it.id == taskId }
        _tasks.value = currentList
    }

    fun updateTaskStatus(taskId: Long, isCompleted: Boolean) {
        val currentList = _tasks.value.orEmpty().map {
            if (it.id == taskId) it.copy(isCompleted = isCompleted) else it
        }
        _tasks.value = currentList
    }

    fun editTask(taskId: Long, newTitle: String, newDescription: String) {
        val currentList = _tasks.value.orEmpty().map {
            if (it.id == taskId) {
                it.copy(title = newTitle, description = newDescription)
            } else it
        }
        _tasks.value = currentList
    }
}