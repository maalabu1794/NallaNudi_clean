package com.nallanudi.app.data.repository

import androidx.lifecycle.LiveData
import com.nallanudi.app.data.db.GlossaryDao
import com.nallanudi.app.data.model.GlossaryTerm

class GlossaryRepository(private val dao: GlossaryDao) {

    fun search(query: String): LiveData<List<GlossaryTerm>> = dao.search(query)

    fun getBySubject(subject: String): LiveData<List<GlossaryTerm>> = dao.getBySubject(subject)

    fun getSavedTerms(): LiveData<List<GlossaryTerm>> = dao.getSavedTerms()

    fun getSavedForFlashcard(): LiveData<List<GlossaryTerm>> = dao.getSavedForFlashcard()

    fun getAll(): LiveData<List<GlossaryTerm>> = dao.getAll()

    suspend fun getRandomTerm(): GlossaryTerm? = dao.getRandomTerm()

    suspend fun toggleSaved(id: Int, saved: Boolean) = dao.updateSavedStatus(id, saved)

    suspend fun getCount(): Int = dao.getCount()
}
