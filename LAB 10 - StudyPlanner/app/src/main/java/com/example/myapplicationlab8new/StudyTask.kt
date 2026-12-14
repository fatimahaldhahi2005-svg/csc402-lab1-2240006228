
package com.example.myapplicationlab8new

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_tasks")
data class StudyTask(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,
    val course: String,

    val isDone: Boolean = false
)
