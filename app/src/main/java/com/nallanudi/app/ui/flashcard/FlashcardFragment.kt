package com.nallanudi.app.ui.flashcard

import android.animation.AnimatorInflater
import android.animation.AnimatorSet
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.nallanudi.app.R
import com.nallanudi.app.data.model.GlossaryTerm
import com.nallanudi.app.databinding.FragmentFlashcardBinding
import com.nallanudi.app.ui.GlossaryViewModel
import com.nallanudi.app.utils.TTSHelper

class FlashcardFragment : Fragment() {

    private var _binding: FragmentFlashcardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: GlossaryViewModel by activityViewModels()
    private lateinit var ttsHelper: TTSHelper

    private var terms = listOf<GlossaryTerm>()
    private var currentIndex = 0
    private var isShowingFront = true

    private lateinit var frontAnim: AnimatorSet
    private lateinit var backAnim: AnimatorSet

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFlashcardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ttsHelper = TTSHelper(requireContext())

        val scale = requireContext().resources.displayMetrics.density
        binding.cardFront.cameraDistance = 8000 * scale
        binding.cardBack.cameraDistance = 8000 * scale

        frontAnim = AnimatorInflater.loadAnimator(requireContext(), R.animator.flip_out) as AnimatorSet
        backAnim = AnimatorInflater.loadAnimator(requireContext(), R.animator.flip_in) as AnimatorSet

        viewModel.flashcardTerms.observe(viewLifecycleOwner) { list ->
            terms = list
            if (list.isNotEmpty()) {
                currentIndex = 0
                showCard()
                binding.emptyFlashcard.visibility = View.GONE
                binding.flashcardContainer.visibility = View.VISIBLE
            } else {
                binding.emptyFlashcard.visibility = View.VISIBLE
                binding.flashcardContainer.visibility = View.GONE
            }
        }

        binding.cardFront.setOnClickListener { flipCard() }
        binding.cardBack.setOnClickListener { flipCard() }

        binding.btnNext.setOnClickListener {
            if (terms.isNotEmpty()) {
                currentIndex = (currentIndex + 1) % terms.size
                isShowingFront = true
                binding.cardBack.visibility = View.GONE
                binding.cardFront.visibility = View.VISIBLE
                showCard()
            }
        }

        binding.btnPrev.setOnClickListener {
            if (terms.isNotEmpty()) {
                currentIndex = if (currentIndex == 0) terms.size - 1 else currentIndex - 1
                isShowingFront = true
                binding.cardBack.visibility = View.GONE
                binding.cardFront.visibility = View.VISIBLE
                showCard()
            }
        }

        binding.btnSpeak.setOnClickListener {
            if (terms.isNotEmpty()) ttsHelper.speak(terms[currentIndex].englishTerm)
        }
    }

    private fun showCard() {
        val term = terms[currentIndex]
        binding.cardFrontEnglish.text = term.englishTerm
        binding.cardFrontPronunciation.text = term.pronunciation
        binding.cardFrontSubject.text = term.subject
        binding.cardBackKannada.text = term.kannadaTerm
        binding.cardBackExplanation.text = term.kannadaExplanation
        binding.cardBackExample.text = if (term.example.isNotEmpty()) "ಉದಾ: ${term.example}" else ""
        binding.tvProgress.text = "${currentIndex + 1} / ${terms.size}"
    }

    private fun flipCard() {
        if (isShowingFront) {
            frontAnim.setTarget(binding.cardFront)
            backAnim.setTarget(binding.cardBack)
            frontAnim.start()
            backAnim.start()
            binding.cardBack.visibility = View.VISIBLE
            isShowingFront = false
        } else {
            frontAnim.setTarget(binding.cardBack)
            backAnim.setTarget(binding.cardFront)
            frontAnim.start()
            backAnim.start()
            binding.cardBack.visibility = View.GONE
            isShowingFront = true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        ttsHelper.shutdown()
        _binding = null
    }
}
