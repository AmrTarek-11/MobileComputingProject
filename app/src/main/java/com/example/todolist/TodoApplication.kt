package com.example.todolist

import android.app.Application

class TodoApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { TodoRepository(database.todoDao()) }
}