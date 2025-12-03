package com.example.todolist

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.TestCoroutineDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runBlockingTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class TodoViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = TestCoroutineDispatcher()

    private lateinit var viewModel: TodoViewModel
    private val repository: TodoRepository = mock()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        val tasks = flowOf(listOf(Todo(1, "Test Task", false)))
        whenever(repository.allTasks).thenReturn(tasks)
        viewModel = TodoViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        testDispatcher.cleanupTestCoroutines()
    }

    @Test
    fun `insert should call repository insert`() = testDispatcher.runBlockingTest {
        val todo = Todo(task = "New Task")
        viewModel.insert(todo)
        verify(repository).insert(todo)
    }

    @Test
    fun `update should call repository update`() = testDispatcher.runBlockingTest {
        val todo = Todo(id = 1, task = "Updated Task", isCompleted = true)
        viewModel.update(todo)
        verify(repository).update(todo)
    }

    @Test
    fun `delete should call repository delete`() = testDispatcher.runBlockingTest {
        val todo = Todo(id = 1, task = "Test Task")
        viewModel.delete(todo)
        verify(repository).delete(todo)
    }
}
