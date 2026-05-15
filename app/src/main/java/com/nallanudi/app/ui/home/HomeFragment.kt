package com.nallanudi.app.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.nallanudi.app.R
import com.nallanudi.app.databinding.FragmentHomeBinding
import com.nallanudi.app.ui.GlossaryViewModel
import com.nallanudi.app.utils.TTSHelper

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: GlossaryViewModel by activityViewModels()
    private lateinit var ttsHelper: TTSHelper

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ttsHelper = TTSHelper(requireContext())

        viewModel.wordOfDay.observe(viewLifecycleOwner) { term ->
            term?.let {
                binding.wotdEnglish.text = it.englishTerm
                binding.wotdKannada.text = it.kannadaTerm
                binding.wotdExplanation.text = it.kannadaExplanation
                binding.wotdSubjectBadge.text = it.subject
                binding.wotdPronunciation.text = "🔊 ${it.pronunciation}"

                binding.btnSpeakWotd.setOnClickListener { _ -> ttsHelper.speak(it.englishTerm) }
                binding.btnSaveWotd.setOnClickListener { _ -> viewModel.toggleSaved(it) }
                binding.btnRefreshWotd.setOnClickListener { viewModel.refreshWordOfDay() }
            }
        }

        binding.btnGoSearch.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_search)
        }

        binding.btnGoMylist.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_mylist)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        ttsHelper.shutdown()
        _binding = null
    }
}
