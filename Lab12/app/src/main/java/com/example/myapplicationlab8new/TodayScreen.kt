
package com.example.myapplicationlab8new

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch

@Composable
fun TodayRoute(viewModel: TodayViewModel = viewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isFocusMode = rememberAirplaneModeOn()
    val context = LocalContext.current

    TodayScreen(
        uiState = uiState,
        isFocusMode = isFocusMode,

        onTaskCheckedChange = { task, done ->
            viewModel.onTaskCheckedChange(task, done)
        },

        onAddTask = { title, course ->
            viewModel.addTask(title, course)
        },

        onDeleteDone = {
            viewModel.deleteDoneTasks()
        },

        onMessageShown = {
            viewModel.onMessageShown()
        },

        onRemindMe = {
            scheduleReminderIn10Seconds(context)
        }
    )
}

@Composable
fun TodayScreen(
    uiState: TodayUiState,
    isFocusMode: Boolean,
    onTaskCheckedChange: (StudyTask, Boolean) -> Unit,
    onAddTask: (String, String) -> Unit,
    onDeleteDone: () -> Unit,
    onMessageShown: () -> Unit,
    onRemindMe: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(uiState.message) {
        uiState.message?.let { message ->
            snackbarHostState.showSnackbar(message)
            onMessageShown()
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = "Today",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Focus Mode card
            if (isFocusMode) {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Focus mode: airplane mode is on. No distractions!",
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }

            // Task title
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Task title") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Course
            OutlinedTextField(
                value = course,
                onValueChange = { course = it },
                label = { Text("Course") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Add task
            Button(
                onClick = {
                    if (title.isNotBlank() && course.isNotBlank()) {
                        onAddTask(title, course)
                        title = ""
                        course = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Task")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Remind me button
            Button(
                onClick = {
                    onRemindMe()

                    scope.launch {
                        snackbarHostState.showSnackbar(
                            "Reminder in 10 seconds. Close the app!"
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Remind me")
            }

            // Help button
            TextButton(
                onClick = {
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            "Tick a task when you finish it"
                        )
                    }
                }
            ) {
                Text("Help")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Delete completed tasks
            TextButton(
                onClick = onDeleteDone
            ) {
                Text("Delete Completed Tasks")
            }

            HorizontalDivider()

            Spacer(modifier = Modifier.height(8.dp))

            // Tasks list
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(
                            Alignment.CenterHorizontally
                        )
                    )
                }

                uiState.tasks.isEmpty() -> {
                    Text("No tasks yet. Add your first one above.")
                }

                else -> {
                    uiState.tasks.forEach { task ->

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Checkbox(
                                checked = task.isDone,
                                onCheckedChange = { done ->
                                    onTaskCheckedChange(task, done)
                                }
                            )

                            Column {
                                Text(
                                    text = task.title,
                                    style = MaterialTheme.typography.bodyLarge
                                )

                                Text(
                                    text = task.course,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }

                        HorizontalDivider()
                    }
                }
            }
        }
    }
}
