package com.example.notesapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.notesapp.databinding.FragmentDetailNotesBinding

/**
 * A simple [Fragment] subclass.
 * Use the [detailNotesFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class detailNotesFragment : Fragment() {

    private var _binding: FragmentDetailNotesBinding? = null
    val binding get() = _binding!!


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
       _binding = FragmentDetailNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val title = arguments?.getString(("title"))
        val description = arguments?.getString("description")
        val dateTime = arguments?.getString("date")

        binding.titleDetailId.text = title
        binding.descriptionDetailId.text = description
        binding.dateDetailId.text = dateTime

    }
}