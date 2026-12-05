

package com.example.myapplicationlab8new

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

// Slide 44
@Composable
fun TodayRoute(viewModel: TodayViewModel = viewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TodayScreen(
        uiState = uiState,
        onTaskCheckedChange = { task, done ->
            viewModel.onTaskCheckedChange(task, done)
        },
        onMessageShown = {
            viewModel.onMessageShown()
        }
    )
}

@Composable
fun TaskRow(
    task: StudyTask,
    onCheckedChange: (StudyTask, Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { done ->
                onCheckedChange(task, done)
            }
        )

        Column {
            Text(task.title)

            Text(
                task.course,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

// Slide 45 and 46
@Composable
fun TodayScreen(
    uiState: TodayUiState,
    onTaskCheckedChange: (StudyTask, Boolean) -> Unit,
    onMessageShown: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(uiState.message) {
        val message = uiState.message

        if (message != null) {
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
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Today",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.headlineMedium
                )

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
            }

            if (uiState.isLoading) {
                CircularProgressIndicator()
            } else {
                uiState.tasks.forEach { task ->
                    TaskRow(
                        task = task,
                        onCheckedChange = onTaskCheckedChange
                    )
                }
            }
        }
    }
}
