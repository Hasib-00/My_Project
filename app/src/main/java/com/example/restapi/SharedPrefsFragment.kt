package com.example.restapi

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.restapi.databinding.FragmentSharedPrefsBinding
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class SharedPrefsFragment : Fragment() {

    private var _binding: FragmentSharedPrefsBinding? = null
    private val binding get() = _binding!!

    private lateinit var sharedPreferences: SharedPreferences
    private val PREF_KEY = "note_list"
    private var notesList = mutableListOf<String>()
    private lateinit var adapter: TextAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSharedPrefsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize SharedPreferences
        sharedPreferences = requireActivity().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)

        // Load existing data
        loadNotes()

        // Setup RecyclerView
        adapter = TextAdapter(notesList)
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        // Save button click
        binding.buttonSave.setOnClickListener {
            val text = binding.editTextInput.text.toString().trim()
            if (text.isNotEmpty()) {
                notesList.add(text)
                saveNotes()
                adapter.notifyDataSetChanged()
                binding.editTextInput.text.clear()
            }
        }
    }

    private fun saveNotes() {
        val json = Gson().toJson(notesList)
        sharedPreferences.edit().putString(PREF_KEY, json).apply()
    }

    private fun loadNotes() {
        val json = sharedPreferences.getString(PREF_KEY, null)
        if (json != null) {
            val type = object : TypeToken<MutableList<String>>() {}.type
            notesList = Gson().fromJson(json, type)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

