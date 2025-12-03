package com.example.todolist

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class TodoDaoTest {

    private lateinit var todoDao: TodoDao
    private lateinit var db: AppDatabase

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Before
    fun createDb() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        todoDao = db.todoDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    @Throws(Exception::class)
    fun insertAndGetTodo() = runBlocking {
        val todo = Todo(task = "Test Task")
        todoDao.insertTask(todo)
        val allTodos = todoDao.getAllTasks().first()
        assertEquals(allTodos[0].task, "Test Task")
    }

    @Test
    @Throws(Exception::class)
    fun updateAndGetTodo() = runBlocking {
        val todo = Todo(task = "Test Task")
        todoDao.insertTask(todo)
        val insertedTodo = todoDao.getAllTasks().first().first()
        val updatedTodo = insertedTodo.copy(isCompleted = true)
        todoDao.updateTask(updatedTodo)
        val allTodos = todoDao.getAllTasks().first()
        assertTrue(allTodos.first().isCompleted)
    }

    @Test
    @Throws(Exception::class)
    fun deleteAndGetTodo() = runBlocking {
        val todo = Todo(task = "Test Task")
        todoDao.insertTask(todo)
        val insertedTodo = todoDao.getAllTasks().first().first()
        todoDao.deleteTask(insertedTodo)
        val allTodos = todoDao.getAllTasks().first()
        assertTrue(allTodos.isEmpty())
    }

    @Test
    @Throws(Exception::class)
    fun getAllTasks() = runBlocking {
        val todo1 = Todo(task = "Task 1")
        val todo2 = Todo(task = "Task 2")
        todoDao.insertTask(todo1)
        todoDao.insertTask(todo2)
        val allTodos = todoDao.getAllTasks().first()
        assertEquals(2, allTodos.size)
    }
}
