package com.example.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Task(
    val text: String,
    var isImportant: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TodoApp()
            }
        }
    }
}

@Composable
fun TodoApp() {
    var text by remember { mutableStateOf("") }
    val taskList = remember { mutableStateListOf<Task>() }

    Column(modifier = Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter Task") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                if (text.isNotBlank()) {
                    taskList.add(Task(text))
                    text = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Task")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {
            items(taskList) { task ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Column {
                        Text(
                            text = task.text + if (task.isImportant) " ⭐" else ""
                        )
                    }

                    Row {

                        // ⭐ Pin Important
                        Button(onClick = {
                            task.isImportant = !task.isImportant
                        }) {
                            Text("⭐")
                        }

                        Spacer(modifier = Modifier.width(5.dp))

                        // ❌ Delete
                        Button(onClick = {
                            taskList.remove(task)
                        }) {
                            Text("Del")
                        }
                    }
                }
            }
        }
    }
}