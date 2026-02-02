package com.example.notesapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.notesapp.models.Note
import java.util.UUID
import kotlin.collections.emptyList

class NotesViewModel: ViewModel() {
    private val _NotesRep = MutableLiveData<List<Note>>(emptyList())
    val Notes: LiveData<List<Note>> get() = _NotesRep

    fun addNote(title: String, description: String) {
        val newNote = Note(UUID.randomUUID().toString(), title, description)
        _NotesRep.value = _NotesRep.value.orEmpty() + newNote
    }
}