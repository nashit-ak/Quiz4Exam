package `in`.bitware.quiz4exam.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import `in`.bitware.quiz4exam.data.model.BookmarkedQuestion
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for bookmarked questions.
 */
@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarked_questions ORDER BY bookmarkedAt DESC")
    fun getAllBookmarkedQuestions(): Flow<List<BookmarkedQuestion>>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarked_questions WHERE questionId = :questionId)")
    fun isBookmarked(questionId: String): Flow<Boolean>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarked_questions WHERE questionId = :questionId)")
    suspend fun isBookmarkedSync(questionId: String): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkedQuestion)

    @Query("DELETE FROM bookmarked_questions WHERE questionId = :questionId")
    suspend fun removeBookmark(questionId: String)

    @Query("SELECT COUNT(*) FROM bookmarked_questions")
    fun getBookmarkCount(): Flow<Int>
}
