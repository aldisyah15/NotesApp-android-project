package com.example.notesapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.notesapp.models.Note
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import java.util.UUID
import kotlin.collections.emptyList

class NotesViewModel: ViewModel() {
    private val _NotesRep = MutableLiveData<List<Note>>(emptyList())
    val Notes: LiveData<List<Note>> get() = _NotesRep

    fun addNote(title: String, description: String) {
        val currentDate = Clock.System.now()
        val dateTime = currentDate.toLocalDateTime(TimeZone.currentSystemDefault())
        val formatDate = "${dateTime.year}- ${dateTime.month}-${dateTime.dayOfMonth}, ${dateTime.hour}-${dateTime.minute}"
        val newNote = Note(UUID.randomUUID().toString(), title, description, formatDate)
        _NotesRep.value = _NotesRep.value.orEmpty() + newNote
    }
}