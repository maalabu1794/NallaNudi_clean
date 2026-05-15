package com.nallanudi.app.ui

import android.app.Application
import androidx.lifecycle.*
import com.nallanudi.app.data.db.AppDatabase
import com.nallanudi.app.data.model.GlossaryTerm
import com.nallanudi.app.data.repository.GlossaryRepository
import kotlinx.coroutines.launch

class GlossaryViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: GlossaryRepository
    val savedTermsLive: LiveData<List<GlossaryTerm>>
    val flashcardTerms: LiveData<List<GlossaryTerm>>

    private val _searchQuery = MutableLiveData("")
    private val _selectedSubject = MutableLiveData("All")
    private val _wordOfDay = MutableLiveData<GlossaryTerm?>()

    val searchQuery: LiveData<String> = _searchQuery
    val selectedSubject: LiveData<String> = _selectedSubject
    val wordOfDay: LiveData<GlossaryTerm?> = _wordOfDay

    val searchResults: LiveData<List<GlossaryTerm>>
    val subjectResults: LiveData<List<GlossaryTerm>>
    val savedTerms: LiveData<List<GlossaryTerm>>

    init {
        val dao = AppDatabase.getDatabase(application).glossaryDao()
        repository = GlossaryRepository(dao)
        savedTermsLive = repository.getSavedTerms()
        flashcardTerms = repository.getSavedForFlashcard()

        searchResults = _searchQuery.switchMap { q -> repository.search(q) }
        subjectResults = _selectedSubject.switchMap { subject ->
            if (subject == "All") repository.getAll()
            else repository.getBySubject(subject)
        }
        savedTerms = repository.getSavedTerms()
        loadWordOfDay()
    }

    fun setSearchQuery(query: String) { _searchQuery.value = query }
    fun setSubject(subject: String) { _selectedSubject.value = subject }

    fun toggleSaved(term: GlossaryTerm) {
        viewModelScope.launch {
            repository.toggleSaved(term.id, !term.isSaved)
        }
    }

    private fun loadWordOfDay() {
        viewModelScope.launch {
            _wordOfDay.value = repository.getRandomTerm()
        }
    }

    fun refreshWordOfDay() { loadWordOfDay() }
}
