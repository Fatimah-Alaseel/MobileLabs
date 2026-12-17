package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class PlannerUiState(
    val greeting: String = "Kawthar",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onCompleteTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Hello, ${uiState.greeting}!", style = MaterialTheme.typography.headlineMedium)
        Text("Your study progress", style = MaterialTheme.typography.titleMedium)
        Text(
            "${uiState.completedTasks} of ${uiState.totalTasks} tasks done",
            style = MaterialTheme.typography.bodyLarge
        )
        Button(
            onClick = onCompleteTask,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text(if (uiState.completedTasks < uiState.totalTasks) "Complete a task" else "All done!")
        }
    }
}

@Composable
fun PlannerHomeRoute() {
    var uiState by remember { mutableStateOf(PlannerUiState()) }

    PlannerHomeScreen(
        uiState = uiState,
        onCompleteTask = {
            if (uiState.completedTasks < uiState.totalTasks) {
                uiState = uiState.copy(completedTasks = uiState.completedTasks + 1)
            }
        }
    )
}

@Preview(showBackground = true, name = "No tasks completed")
@Composable
private fun PlannerHomePreview() {
    MaterialTheme {
        PlannerHomeScreen(PlannerUiState("Kawthar", 7, 0), onCompleteTask = {})
    }
}

@Preview(showBackground = true, name = "All tasks completed")
@Composable
private fun PlannerHomeAllDonePreview() {
    MaterialTheme {
        PlannerHomeScreen(PlannerUiState("Kawthar", 7, 7), onCompleteTask = {})
    }
}
