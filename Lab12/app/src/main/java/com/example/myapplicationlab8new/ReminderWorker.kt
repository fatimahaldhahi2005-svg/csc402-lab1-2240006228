
package com.example.myapplicationlab8new

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class ReminderWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val database = StudyDatabase.getDatabase(applicationContext)
            val unfinishedCount = database.studyTaskDao().countUnfinished()

            if (unfinishedCount > 0) {
                showReminder(applicationContext, unfinishedCount)
            }

            Result.success()
        } catch (exception: Exception) {
            Result.retry()
        }
    }
}

