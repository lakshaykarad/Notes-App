package com.example.notesapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao{
    @Insert
    suspend fun insert(Notes : Note)

    @Delete
    suspend fun delete(Notes: Note)

    @Query("SELECT * FROM notes ORDER BY timestamp DESC")
    fun getAllNotes() : Flow<List<Note>>

}