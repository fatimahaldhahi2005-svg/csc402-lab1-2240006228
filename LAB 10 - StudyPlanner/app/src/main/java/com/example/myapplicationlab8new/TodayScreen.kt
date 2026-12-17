

package com.example.myapplicationlab8new

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TodayRoute(viewModel: TodayViewModel = viewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TodayScreen(
        uiState = uiState,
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
        }
    )
}

@Composable
fun TodayScreen(
    uiState: TodayUiState,
    onTaskCheckedChange: (StudyTask, Boolean) -> Unit,
    onAddTask: (String, String) -> Unit,
    onDeleteDone: () -> Unit,
    onMessageShown: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }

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

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Task title") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = course,
                onValueChange = { course = it },
                label = { Text("Course") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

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

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(
                onClick = onDeleteDone
            ) {
                Text("Delete Completed Tasks")
            }

            HorizontalDivider()

            Spacer(modifier = Modifier.height(8.dp))

            if (uiState.isLoading) {

                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

            } else if (uiState.tasks.isEmpty()) {

                Text("No tasks yet. Add your first one above.")

            } else {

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
