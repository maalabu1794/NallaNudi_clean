package com.nallanudi.app.ui.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nallanudi.app.R
import com.nallanudi.app.data.model.GlossaryTerm
import com.nallanudi.app.databinding.ItemTermBinding

class TermAdapter(
    private val onSpeakClick: (GlossaryTerm) -> Unit,
    private val onSaveClick: (GlossaryTerm) -> Unit
) : ListAdapter<GlossaryTerm, TermAdapter.TermViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TermViewHolder {
        val binding = ItemTermBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TermViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TermViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TermViewHolder(private val binding: ItemTermBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(term: GlossaryTerm) {
            binding.tvEnglish.text = term.englishTerm
            binding.tvKannada.text = term.kannadaTerm
            binding.tvExplanation.text = term.kannadaExplanation
            binding.tvSubject.text = term.subject
            binding.tvPronunciation.text = term.pronunciation

            if (term.example.isNotEmpty()) {
                binding.tvExample.text = "ಉದಾಹರಣೆ: ${term.example}"
                binding.tvExample.visibility = android.view.View.VISIBLE
            } else {
                binding.tvExample.visibility = android.view.View.GONE
            }

            val saveIcon = if (term.isSaved) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark
            binding.btnSave.setImageResource(saveIcon)

            binding.btnSpeak.setOnClickListener { onSpeakClick(term) }
            binding.btnSave.setOnClickListener { onSaveClick(term) }

            // Subject badge color
            val colorRes = when (term.subject) {
                "Science" -> R.color.subject_science
                "Math" -> R.color.subject_math
                "Commerce" -> R.color.subject_commerce
                else -> R.color.subject_general
            }
            binding.tvSubject.setBackgroundColor(binding.root.context.getColor(colorRes))
        }
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<GlossaryTerm>() {
            override fun areItemsTheSame(a: GlossaryTerm, b: GlossaryTerm) = a.id == b.id
            override fun areContentsTheSame(a: GlossaryTerm, b: GlossaryTerm) = a == b
        }
    }
}
