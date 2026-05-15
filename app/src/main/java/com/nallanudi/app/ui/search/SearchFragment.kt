package com.nallanudi.app.ui.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.google.android.material.chip.Chip
import com.nallanudi.app.R
import com.nallanudi.app.databinding.FragmentSearchBinding
import com.nallanudi.app.ui.GlossaryViewModel
import com.nallanudi.app.utils.TTSHelper

class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!
    private val viewModel: GlossaryViewModel by activityViewModels()
    private lateinit var adapter: TermAdapter
    private lateinit var ttsHelper: TTSHelper

    private val subjects = listOf("All", "Science", "Math", "Commerce")

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ttsHelper = TTSHelper(requireContext())

        adapter = TermAdapter(
            onSpeakClick = { term -> ttsHelper.speak(term.englishTerm) },
            onSaveClick = { term -> viewModel.toggleSaved(term) }
        )
        binding.recyclerTerms.adapter = adapter

        // Subject chips
        subjects.forEach { subject ->
            val chip = Chip(requireContext()).apply {
                text = subject
                isCheckable = true
                isChecked = subject == "All"
                setChipBackgroundColorResource(R.color.chip_selector)
                setTextColor(resources.getColorStateList(R.color.chip_text_selector, null))
            }
            chip.setOnClickListener {
                binding.chipGroupSubjects.clearCheck()
                chip.isChecked = true
                viewModel.setSubject(subject)
                val query = binding.searchInput.text.toString()
                if (query.isEmpty()) {
                    viewModel.subjectResults.observe(viewLifecycleOwner) { terms ->
                        adapter.submitList(terms)
                        binding.emptyState.visibility = if (terms.isEmpty()) View.VISIBLE else View.GONE
                    }
                }
            }
            binding.chipGroupSubjects.addView(chip)
        }

        binding.searchInput.addTextChangedListener { editable ->
            val q = editable.toString().trim()
            viewModel.setSearchQuery(q)
        }

        viewModel.searchResults.observe(viewLifecycleOwner) { terms ->
            val q = binding.searchInput.text.toString().trim()
            if (q.isNotEmpty()) {
                adapter.submitList(terms)
                binding.emptyState.visibility = if (terms.isEmpty()) View.VISIBLE else View.GONE
            }
        }

        viewModel.subjectResults.observe(viewLifecycleOwner) { terms ->
            val q = binding.searchInput.text.toString().trim()
            if (q.isEmpty()) {
                adapter.submitList(terms)
                binding.emptyState.visibility = if (terms.isEmpty()) View.VISIBLE else View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        ttsHelper.shutdown()
        _binding = null
    }
}
