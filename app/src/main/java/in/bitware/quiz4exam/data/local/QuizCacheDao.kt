package `in`.bitware.quiz4exam.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import `in`.bitware.quiz4exam.data.local.entity.CachedQuestionEntity
import `in`.bitware.quiz4exam.data.local.entity.CachedSubjectEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for offline-first cached subjects and bilingual quiz questions.
 * All reactive queries return [Flow] and all mutations are [suspend] functions.
 */
@Dao
interface QuizCacheDao {

    @Query("SELECT * FROM cached_subjects ORDER BY subjectId ASC")
    fun observeAllSubjects(): Flow<List<CachedSubjectEntity>>

    @Query("SELECT * FROM cached_subjects ORDER BY subjectId ASC")
    suspend fun getAllSubjectsOnce(): List<CachedSubjectEntity>

    @Query("SELECT * FROM cached_subjects WHERE subjectId = :subjectId LIMIT 1")
    suspend fun getSubjectById(subjectId: String): CachedSubjectEntity?

    @Query(
        """
        SELECT * FROM cached_questions
        WHERE subjectId = :subjectId AND levelNumber = :levelNumber
        ORDER BY questionOrder ASC, questionId ASC
        """
    )
    fun observeQuestions(subjectId: String, levelNumber: Int): Flow<List<CachedQuestionEntity>>

    @Query(
        """
        SELECT * FROM cached_questions
        WHERE subjectId = :subjectId AND levelNumber = :levelNumber
        ORDER BY questionOrder ASC, questionId ASC
        """
    )
    suspend fun getQuestionsOnce(subjectId: String, levelNumber: Int): List<CachedQuestionEntity>

    @Query("SELECT * FROM cached_questions WHERE uid IN (:uids)")
    suspend fun getQuestionsByUids(uids: List<String>): List<CachedQuestionEntity>

    @Query(
        """
        SELECT COUNT(*) FROM cached_questions
        WHERE subjectId = :subjectId AND levelNumber = :levelNumber
        """
    )
    suspend fun getQuestionCountForLevel(subjectId: String, levelNumber: Int): Int

    @Query("SELECT COUNT(*) FROM cached_questions")
    suspend fun getTotalQuestionCount(): Int

    @Query("SELECT COUNT(*) FROM cached_questions")
    fun observeTotalQuestionCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM cached_subjects")
    fun observeTotalSubjectCount(): Flow<Int>

    @Query("SELECT MAX(lastSyncedAt) FROM cached_subjects")
    fun observeLastSyncedAt(): Flow<Long?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSubjects(subjects: List<CachedSubjectEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSubject(subject: CachedSubjectEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuestions(questions: List<CachedQuestionEntity>)

    @Query("UPDATE cached_subjects SET lastSyncedAt = :syncedAt WHERE subjectId = :subjectId")
    suspend fun updateSubjectLastSyncedAt(subjectId: String, syncedAt: Long)

    @Query("UPDATE cached_subjects SET lastSyncedAt = :syncedAt")
    suspend fun updateAllSubjectsLastSyncedAt(syncedAt: Long)

    @Transaction
    suspend fun seedCatalogAndQuestions(
        subjects: List<CachedSubjectEntity>,
        questions: List<CachedQuestionEntity>
    ) {
        upsertSubjects(subjects)
        upsertQuestions(questions)
    }
}
