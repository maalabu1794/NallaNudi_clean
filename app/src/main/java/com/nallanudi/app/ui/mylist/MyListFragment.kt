package com.nallanudi.app.ui.mylist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.nallanudi.app.R
import com.nallanudi.app.databinding.FragmentMylistBinding
import com.nallanudi.app.ui.GlossaryViewModel
import com.nallanudi.app.ui.search.TermAdapter
import com.nallanudi.app.utils.TTSHelper

class MyListFragment : Fragment() {

    private var _binding: FragmentMylistBinding? = null
    private val binding get() = _binding!!
    private val viewModel: GlossaryViewModel by activityViewModels()
    private lateinit var adapter: TermAdapter
    private lateinit var ttsHelper: TTSHelper

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMylistBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ttsHelper = TTSHelper(requireContext())

        adapter = TermAdapter(
            onSpeakClick = { term -> ttsHelper.speak(term.englishTerm) },
            onSaveClick = { term -> viewModel.toggleSaved(term) }
        )
        binding.recyclerSaved.adapter = adapter

        viewModel.savedTermsLive.observe(viewLifecycleOwner) { terms ->
            adapter.submitList(terms)
            binding.emptyState.visibility = if (terms.isEmpty()) View.VISIBLE else View.GONE
            binding.recyclerSaved.visibility = if (terms.isEmpty()) View.GONE else View.VISIBLE
            binding.btnFlashcard.visibility = if (terms.isEmpty()) View.GONE else View.VISIBLE
            binding.tvCount.text = "${terms.size} ಪದಗಳು ಉಳಿಸಲಾಗಿದೆ"
        }

        binding.btnFlashcard.setOnClickListener {
            findNavController().navigate(R.id.action_mylist_to_flashcard)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        ttsHelper.shutdown()
        _binding = null
    }
}
