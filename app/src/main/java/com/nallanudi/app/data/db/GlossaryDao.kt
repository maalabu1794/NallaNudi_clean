package com.nallanudi.app.data.db

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nallanudi.app.data.model.GlossaryTerm

@Dao
interface GlossaryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(terms: List<GlossaryTerm>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(term: GlossaryTerm)

    @Query("SELECT * FROM glossary_terms WHERE englishTerm LIKE '%' || :query || '%' OR kannadaTerm LIKE '%' || :query || '%' ORDER BY englishTerm ASC")
    fun search(query: String): LiveData<List<GlossaryTerm>>

    @Query("SELECT * FROM glossary_terms WHERE subject = :subject ORDER BY englishTerm ASC")
    fun getBySubject(subject: String): LiveData<List<GlossaryTerm>>

    @Query("SELECT * FROM glossary_terms WHERE isSaved = 1 ORDER BY englishTerm ASC")
    fun getSavedTerms(): LiveData<List<GlossaryTerm>>

    @Query("UPDATE glossary_terms SET isSaved = :saved WHERE id = :id")
    suspend fun updateSavedStatus(id: Int, saved: Boolean)

    @Query("SELECT * FROM glossary_terms ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomTerm(): GlossaryTerm?

    @Query("SELECT * FROM glossary_terms WHERE isSaved = 1 ORDER BY RANDOM()")
    fun getSavedForFlashcard(): LiveData<List<GlossaryTerm>>

    @Query("SELECT COUNT(*) FROM glossary_terms")
    suspend fun getCount(): Int

    @Query("SELECT * FROM glossary_terms ORDER BY englishTerm ASC")
    fun getAll(): LiveData<List<GlossaryTerm>>
}
