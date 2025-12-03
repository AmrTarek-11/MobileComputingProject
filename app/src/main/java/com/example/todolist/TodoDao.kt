package com.example.todolist

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {
    @Query("SELECT * FROM todo_table ORDER BY id ASC")
    fun getAllTasks(): Flow<List<Todo>>

    @Insert
    suspend fun insertTask(todo: Todo)

    @Update
    suspend fun updateTask(todo: Todo)

    @Delete
    suspend fun deleteTask(todo: Todo)
}
