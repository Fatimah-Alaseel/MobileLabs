package com.example.lab6

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class StudyPlannerUiState(
    val tasks: List<String> = emptyList()
)

class StudyPlannerViewModel : ViewModel() {
    var uiState by mutableStateOf(StudyPlannerUiState())
        private set

    fun addTask(title: String) {
        // TODO 1 - Add the task to a new state
        if (title.isNotBlank()) {
            uiState = uiState.copy(tasks = uiState.tasks + title.trim())
        }
    }
}
