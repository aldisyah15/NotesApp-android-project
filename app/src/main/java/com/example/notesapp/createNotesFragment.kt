package com.example.notesapp

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels // PENTING: Gunakan activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.notesapp.databinding.FragmentCreateNotesBinding
import com.example.notesapp.viewmodel.NotesViewModel

class createNotesFragment : Fragment() {

    // Ganti by viewModels() menjadi by activityViewModels()
    private val viewModel: NotesViewModel by activityViewModels()

    private var _binding: FragmentCreateNotesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCreateNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnIDCreateNote.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = binding.etTitle.text.toString()
        val description = binding.etDescription.text.toString()

        if(title.isNotEmpty() && description.isNotEmpty()) {

            // Simpan ke ViewModel
            viewModel.addNote(title, description)

            // Setelah simpan, langsung balik ke Home agar RecyclerView terupdate
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}