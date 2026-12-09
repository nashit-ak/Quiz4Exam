package `in`.bitware.quiz4exam.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import `in`.bitware.quiz4exam.data.local.entity.CachedQuestionEntity
import `in`.bitware.quiz4exam.data.local.entity.CachedSubjectEntity
import `in`.bitware.quiz4exam.data.model.BookmarkedQuestion

/**
 * Main Room Database for local persistence and offline-first quiz caching in Quiz4Exam.
 * Version 2 adds indexed [CachedSubjectEntity] and [CachedQuestionEntity] tables while
 * preserving existing [BookmarkedQuestion] records via [MIGRATION_1_2].
 */
@Database(
    entities = [
        BookmarkedQuestion::class,
        CachedSubjectEntity::class,
        CachedQuestionEntity::class
    ],
    version = 2,
    exportSchema = false
)
@TypeConverters(StringListConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun quizCacheDao(): QuizCacheDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `cached_subjects` (
                        `subjectId` TEXT NOT NULL,
                        `titleEn` TEXT NOT NULL,
                        `titleHi` TEXT NOT NULL,
                        `totalLevels` INTEGER NOT NULL,
                        `lastSyncedAt` INTEGER NOT NULL,
                        PRIMARY KEY(`subjectId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `cached_questions` (
                        `uid` TEXT NOT NULL,
                        `subjectId` TEXT NOT NULL,
                        `levelNumber` INTEGER NOT NULL,
                        `questionOrder` INTEGER NOT NULL,
                        `questionId` INTEGER NOT NULL,
                        `category` TEXT NOT NULL,
                        `correctOptionIndex` INTEGER NOT NULL,
                        `questionHi` TEXT NOT NULL,
                        `optionsHiJson` TEXT NOT NULL,
                        `explanationHi` TEXT NOT NULL,
                        `questionEn` TEXT NOT NULL,
                        `optionsEnJson` TEXT NOT NULL,
                        `explanationEn` TEXT NOT NULL,
                        PRIMARY KEY(`uid`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_cached_questions_subjectId` ON `cached_questions` (`subjectId`)"
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_cached_questions_subjectId_levelNumber` ON `cached_questions` (`subjectId`, `levelNumber`)"
                )
            }
        }

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "quiz4exam_database"
                )
                    .addMigrations(MIGRATION_1_2)
                    .fallbackToDestructiveMigration(dropAllTables = false)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
