

package com.example.myapplicationlab8new

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyTaskDao {

    @Query("SELECT * FROM study_tasks ORDER BY id")
    fun getAllTasks(): Flow<List<StudyTask>>

    @Insert
    suspend fun insertTask(task: StudyTask)

    @Update
    suspend fun updateTask(task: StudyTask)

    @Delete
    suspend fun deleteTask(task: StudyTask)

    @Query("DELETE FROM study_tasks WHERE isDone = 1")
    suspend fun deleteDoneTasks()

    // Count unfinished tasks
    @Query("SELECT COUNT(*) FROM study_tasks WHERE isDone = 0")
    suspend fun countUnfinished(): Int
}
