package `in`.bitware.quiz4exam.data.repository

import android.content.Context
import `in`.bitware.quiz4exam.data.local.AppDatabase
import `in`.bitware.quiz4exam.data.local.BookmarkDao
import `in`.bitware.quiz4exam.data.model.BookmarkedQuestion
import `in`.bitware.quiz4exam.data.model.QuestionItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

/**
 * Repository managing question bookmarking and revision data persistence using Room.
 */
class BookmarkRepository(
    private val bookmarkDao: BookmarkDao
) {
    companion object {
        @Volatile
        private var INSTANCE: BookmarkRepository? = null

        fun getInstance(context: Context): BookmarkRepository {
            return INSTANCE ?: synchronized(this) {
                val db = AppDatabase.getInstance(context)
                val instance = BookmarkRepository(db.bookmarkDao())
                INSTANCE = instance
                instance
            }
        }
    }

    /**
     * Flow emitting all bookmarked questions ordered by bookmark timestamp (latest first).
     */
    fun getAllBookmarkedQuestions(): Flow<List<BookmarkedQuestion>> =
        bookmarkDao.getAllBookmarkedQuestions()

    /**
     * Flow emitting whether a specific question UID is bookmarked.
     */
    fun isBookmarked(questionId: String): Flow<Boolean> =
        bookmarkDao.isBookmarked(questionId)

    /**
     * Flow emitting the total count of bookmarked questions.
     */
    fun getBookmarkCount(): Flow<Int> =
        bookmarkDao.getBookmarkCount()

    /**
     * Toggles bookmark state for a given question.
     * @return true if the question is now bookmarked, false if it was removed.
     */
    suspend fun toggleBookmark(
        questionId: String,
        question: QuestionItem,
        subjectId: String = "reasoning",
        subjectTitle: String = "Mental Ability & Reasoning"
    ): Boolean = withContext(Dispatchers.IO) {
        val currentlyBookmarked = bookmarkDao.isBookmarkedSync(questionId)
        if (currentlyBookmarked) {
            bookmarkDao.removeBookmark(questionId)
            false
        } else {
            val bookmarkedQuestion = BookmarkedQuestion(
                questionId = questionId,
                subjectId = subjectId,
                subjectTitle = subjectTitle,
                questionText = question.questionText,
                options = question.options,
                correctOptionIndex = question.correctOptionIndex,
                explanation = question.explanation.ifBlank { null },
                bookmarkedAt = System.currentTimeMillis()
            )
            bookmarkDao.insertBookmark(bookmarkedQuestion)
            true
        }
    }

    /**
     * Directly removes a question from bookmarks.
     */
    suspend fun removeBookmark(questionId: String) = withContext(Dispatchers.IO) {
        bookmarkDao.removeBookmark(questionId)
    }
}
