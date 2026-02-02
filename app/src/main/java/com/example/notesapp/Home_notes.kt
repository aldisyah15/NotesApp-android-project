package com.example.notesapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.adapter.NotesAdapter
import com.example.notesapp.viewmodel.NotesViewModel

class Home_notes : Fragment(R.layout.fragment_home_notes) {

    // 1. Inisialisasi ViewModel
    private val viewModel: NotesViewModel by activityViewModels()
    private lateinit var notesAdapter: NotesAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 2. Setup RecyclerView & Adapter
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewHome)

        notesAdapter = NotesAdapter(emptyList()) { note ->
            // Aksi saat item diklik (contoh: munculkan pesan)
            val bundle = Bundle().apply {
                putString("noteId", note.id)
                putString("title", note.title)
                putString("description", note.description)
                putString("date", note.dateTime)
            }

            findNavController().navigate(R.id.detailNotesFragment, bundle)
        }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = notesAdapter

        // 3. Observasi Data dari ViewModel
        viewModel.Notes.observe(viewLifecycleOwner) { listNote ->
            // Setiap kali isi 'Notes' di ViewModel berubah, kode ini akan jalan
            notesAdapter.updateData(listNote)
        }
    }
}