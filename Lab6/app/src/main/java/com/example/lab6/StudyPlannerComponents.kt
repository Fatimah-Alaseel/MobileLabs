package com.example.lab6

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab6.ui.theme.Lab6Theme

@Composable
fun TaskCount(count: Int, modifier: Modifier = Modifier) {
    Text(
        text = "You have $count study tasks",
        modifier = modifier,
        style = MaterialTheme.typography.bodyLarge
    )
}

@Composable
fun AddTaskRow(
    text: String,
    onTextChange: (String) -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            // TODO 7 - Wire the input row
            value = text,
            onValueChange = onTextChange,
            label = { Text("New task") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )
        Button(onClick = onAdd) {
            Text("Add")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddTaskRowPreview() {
    Lab6Theme {
        AddTaskRow(
            text = "Read Ch. 2",
            onTextChange = {},
            onAdd = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
