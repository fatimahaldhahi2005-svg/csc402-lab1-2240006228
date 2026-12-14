
package com.example.myapplicationlab8new

import kotlinx.coroutines.flow.Flow

class TaskRepository(
    private val studyTaskDao: StudyTaskDao
) {

    fun getAllTasks(): Flow<List<StudyTask>> {
        return studyTaskDao.getAllTasks()
    }

    suspend fun insertTask(task: StudyTask) {
        studyTaskDao.insertTask(task)
    }

    suspend fun updateTask(task: StudyTask) {
        studyTaskDao.updateTask(task)
    }

    suspend fun deleteTask(task: StudyTask) {
        studyTaskDao.deleteTask(task)
    }

    suspend fun deleteDoneTasks() {
        studyTaskDao.deleteDoneTasks()
    }
}
