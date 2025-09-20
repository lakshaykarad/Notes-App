package com.example.notesapp.ui.theme.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.notesapp.data.Note
import com.example.notesapp.ui.theme.ViewModel.NotesViewModel
import java.util.Date


@Composable
fun NoteScreen(
    viewModel: NotesViewModel
) {
    // getAllNotes, title, content
    val notes by viewModel.getAllNotes.collectAsState(initial = emptyList())
    var title by rememberSaveable{mutableStateOf("")}
    var content by rememberSaveable {mutableStateOf("")}

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        OutlinedTextField(
            value = title,
            onValueChange = {title = it},
            label = { Text("Title") },
            maxLines = 2,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = content,
            onValueChange = {content = it},
            label = { Text("Description") },
            maxLines = 5,
            modifier = Modifier.fillMaxWidth()
        )

        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ){
            Button(
                onClick = {
                    if(title.isNotBlank()){
                        viewModel.addNote(title.trim(), content.trim())
                        title
                        content
                    }
                }
            ) {
                Text("Add")
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Notes",
            style = MaterialTheme.typography.titleMedium
        )
        Row(
            modifier = Modifier.fillMaxWidth()
        ){
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ){
                items(notes){notes->
                    NoteItem( note = notes, onDelete = {viewModel.deleteNote(it)})
                    Spacer(modifier = Modifier.height(6.dp))
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

@Composable
private fun NoteItem(
    modifier: Modifier = Modifier,
    note: Note,
    onDelete: (Note) -> Unit)
{
    Card (
        modifier = Modifier.fillMaxSize(),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(8.dp)
    ){
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),

            ) {
                Text(
                    text = note.title,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = note.content,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = Date(note.timestamp).toString(),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

            }
            TextButton(
                onClick = { onDelete(note) }
            ) {
                Text("Delete")
            }
        }

    }
}