
package com.example.myapplicationlab8new

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

private const val DAILY_REMINDER_WORK = "daily_reminder"
private const val ONE_TIME_REMINDER_WORK = "one_time_reminder"

// Schedule a daily reminder
fun scheduleDailyReminder(context: Context) {
    val dailyWorkRequest =
        PeriodicWorkRequestBuilder<ReminderWorker>(
            1, TimeUnit.DAYS
        ).build()

    WorkManager.getInstance(context).enqueueUniquePeriodicWork(
        DAILY_REMINDER_WORK,
        ExistingPeriodicWorkPolicy.KEEP,
        dailyWorkRequest
    )
}

// Schedule a reminder after 10 seconds
fun scheduleReminderIn10Seconds(context: Context) {
    val reminderRequest =
        OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(10, TimeUnit.SECONDS)
            .build()

    WorkManager.getInstance(context).enqueueUniqueWork(
        ONE_TIME_REMINDER_WORK,
        ExistingWorkPolicy.KEEP,
        reminderRequest
    )
}
