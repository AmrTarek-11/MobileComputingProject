package com.example.todolist

import kotlinx.coroutines.flow.Flow

class TodoRepository(private val todoDao: TodoDao) {

    val allTasks: Flow<List<Todo>> = todoDao.getAllTasks()

    suspend fun insert(todo: Todo) {
        todoDao.insertTask(todo)
    }

    suspend fun update(todo: Todo) {
        todoDao.updateTask(todo)
    }

    suspend fun delete(todo: Todo) {
        todoDao.deleteTask(todo)
    }
}
