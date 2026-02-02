package com.example.notesapp.models

import java.util.UUID

data class Note (
    val id: String,
    val title: String,
    val description: String,
    val dateTime: String
    )