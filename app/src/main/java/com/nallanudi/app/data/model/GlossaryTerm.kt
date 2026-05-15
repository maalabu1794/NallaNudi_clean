package com.nallanudi.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "glossary_terms")
data class GlossaryTerm(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val englishTerm: String,
    val kannadaTerm: String,
    val kannadaExplanation: String,
    val pronunciation: String,
    val subject: String,       // Science, Math, Commerce, General
    val example: String = "",
    val isSaved: Boolean = false
)
