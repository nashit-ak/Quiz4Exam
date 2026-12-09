package `in`.bitware.quiz4exam.data.local

import androidx.room.TypeConverter
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types

/**
 * Room TypeConverter for converting List<String> to JSON String and back using Moshi.
 * Works identically on Android runtime and pure JVM tests without Android stub dependencies.
 */
class StringListConverter {
    companion object {
        private val moshi: Moshi = Moshi.Builder().build()
        private val listType = Types.newParameterizedType(List::class.java, String::class.java)
        private val adapter = moshi.adapter<List<String>>(listType)
    }

    @TypeConverter
    fun fromStringList(value: List<String>?): String {
        if (value == null) return "[]"
        return adapter.toJson(value)
    }

    @TypeConverter
    fun toStringList(value: String?): List<String> {
        if (value.isNullOrBlank()) return emptyList()
        return try {
            adapter.fromJson(value) ?: emptyList()
        } catch (_: Exception) {
            emptyList()
        }
    }
}
