package com.example.notesapp.ui.theme.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.data.Note
import com.example.notesapp.data.NoteDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class NotesViewModel (application: Application) : AndroidViewModel(application){
    private var noteDao = NoteDatabase.getDatabase(application).noteDao()

    val getAllNotes : Flow<List<Note>> = noteDao.getAllNotes()

    fun addNote(tiltle : String, content : String){
        val note = Note(title = tiltle, content = content)
        viewModelScope.launch(Dispatchers.IO) {
            noteDao.insert(note)
        }
    }
    fun deleteNote(note: Note){
        viewModelScope.launch(Dispatchers.IO) {
            noteDao.delete(note)
        }
    }

}