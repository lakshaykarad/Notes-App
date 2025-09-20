package com.example.notesapp
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.notesapp.data.Note
import java.util.*

@Composable
fun NotesScreenUI() {
    // Dummy notes for UI preview
    var notes by remember {
        mutableStateOf(
            listOf(
                Note(title = "Shopping List", content = "Milk, Eggs, Bread", timestamp = System.currentTimeMillis()),
                Note(title = "Workout Plan", content = "Pushups, Situps, Running", timestamp = System.currentTimeMillis() - 600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000),
                Note(title = "Meeting Notes", content = "Discuss project timeline", timestamp = System.currentTimeMillis() - 3600000)
            )
        )
    }

    var title by rememberSaveable { mutableStateOf("") }
    var content by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("Description") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        // Add note to dummy list
                        notes = notes + Note(title = title.trim(), content = content.trim(), timestamp = System.currentTimeMillis())
                        title = ""
                        content = ""
                    }
                }
            ) {
                Text("Add")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Notes", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(notes) { note ->
                NoteItem(note = note, onDelete = {
                    // Delete from dummy list
                    notes = notes - it
                })
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun NoteItem(note: Note, onDelete: (Note) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = note.title,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = note.content,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = Date(note.timestamp).toString(),
                    style = MaterialTheme.typography.bodySmall
                )
            }
            TextButton(onClick = { onDelete(note) }) {
                Text("Delete")
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun NotesScreenUIPreview() {
    NotesScreenUI()
}
