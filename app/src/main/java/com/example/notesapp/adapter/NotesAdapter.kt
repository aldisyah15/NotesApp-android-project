package com.example.notesapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.databinding.ItemNoteBinding
import com.example.notesapp.models.Note

class NotesAdapter(
    private var noteList: List<Note>,
    private val onNotesClick : (Note) -> Unit
): RecyclerView.Adapter<NotesAdapter.NoteViewHolder>() {
    fun updateData(newList: List<Note>) {
        this.noteList = newList
        notifyDataSetChanged() // Ini akan memberi tahu RecyclerView untuk menggambar ulang listnya
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    class NoteViewHolder(val binding: ItemNoteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = noteList[position]

        holder.binding.judulHome.text = note.title
        holder.binding.deskripsiHome.text = note.description

        holder.binding.root.setOnClickListener {
            onNotesClick(note)
        }
    }

    override fun getItemCount(): Int {
        return noteList.size
    }
}