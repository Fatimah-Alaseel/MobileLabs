package com.example.lab6

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab6.ui.theme.Lab6Theme

@Composable
fun StudyPlannerRoute(viewModel: StudyPlannerViewModel = viewModel()) {
    // TODO 2 - Save the draft across rotation
    var draft by rememberSaveable { mutableStateOf("") }
    var reminder by rememberSaveable { mutableStateOf(false) }

    StudyPlannerScreen(
        uiState = viewModel.uiState,
        draft = draft,
        // TODO 3 - Store the new draft
        onDraftChange = { draft = it },
        // TODO 4 - Add the task and clear the field
        onAddTask = {
            viewModel.addTask(draft)
            draft = ""
        },
        reminder = reminder,
        onReminderChange = { reminder = it }
    )
}

@Composable
fun StudyPlannerScreen(
    uiState: StudyPlannerUiState,
    draft: String,
    onDraftChange: (String) -> Unit,
    onAddTask: () -> Unit,
    reminder: Boolean,
    onReminderChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Study Planner", style = MaterialTheme.typography.headlineMedium)
        TaskCount(count = uiState.tasks.size)

        // TODO 5 - Show the input row
        AddTaskRow(
            text = draft,
            onTextChange = onDraftChange,
            onAdd = onAddTask
        )

        // TODO 6 - Show every task
        uiState.tasks.forEach { task ->
            Text("• $task")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Daily study reminder")
            Switch(
                checked = reminder,
                onCheckedChange = onReminderChange
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StudyPlannerScreenPreview() {
    Lab6Theme {
        StudyPlannerScreen(
            uiState = StudyPlannerUiState(listOf("Read Ch. 2", "Finish Lab 6")),
            draft = "Review notes",
            onDraftChange = {},
            onAddTask = {},
            reminder = true,
            onReminderChange = {}
        )
    }
}
