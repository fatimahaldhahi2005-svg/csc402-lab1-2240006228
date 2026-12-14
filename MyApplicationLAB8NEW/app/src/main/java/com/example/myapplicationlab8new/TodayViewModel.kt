
package com.example.myapplicationlab8new

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodayViewModel(application: Application) : AndroidViewModel(application) {

    private val database = StudyDatabase.getDatabase(application)

    private val repository = TaskRepository(database.studyTaskDao())

    private val _uiState = MutableStateFlow(TodayUiState())
    val uiState: StateFlow<TodayUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllTasks().collect { tasks ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        tasks = tasks
                    )
                }
            }
        }
    }

    fun addTask(title: String, course: String) {
        if (title.isBlank() || course.isBlank()) return

        viewModelScope.launch {
            repository.insertTask(
                StudyTask(
                    title = title.trim(),
                    course = course.trim()
                )
            )

            _uiState.update {
                it.copy(message = "Task added")
            }
        }
    }

    fun onTaskCheckedChange(task: StudyTask, done: Boolean) {
        viewModelScope.launch {
            repository.updateTask(
                task.copy(isDone = done)
            )

            _uiState.update {
                it.copy(
                    message = if (done) "Marked as done" else null
                )
            }
        }
    }

    fun deleteDoneTasks() {
        viewModelScope.launch {
            repository.deleteDoneTasks()

            _uiState.update {
                it.copy(message = "Completed tasks deleted")
            }
        }
    }

    fun onMessageShown() {
        _uiState.update {
            it.copy(message = null)
        }
    }
}
