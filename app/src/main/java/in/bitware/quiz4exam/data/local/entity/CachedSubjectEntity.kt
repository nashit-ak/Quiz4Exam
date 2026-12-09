package `in`.bitware.quiz4exam.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity caching competitive exam subject metadata and sync freshness timestamps.
 */
@Entity(tableName = "cached_subjects")
data class CachedSubjectEntity(
    @PrimaryKey
    val subjectId: String,
    val titleEn: String,
    val titleHi: String,
    val totalLevels: Int = 10,
    val lastSyncedAt: Long = 0L
)
