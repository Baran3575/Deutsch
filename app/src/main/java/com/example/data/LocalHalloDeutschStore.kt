package com.example.data

import android.content.Context
import com.google.firebase.Timestamp
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.UUID

/**
 * On-device persistent store used only when an APK is built without Firebase
 * configuration (google-services.json absent, e.g. standalone GitHub Actions builds).
 * Never accesses Firestore or Firebase Auth.
 */
class LocalHalloDeutschStore(context: Context) : HalloDeutschStore {

    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_FILE,
        Context.MODE_PRIVATE
    )

    private val progressFlow = MutableStateFlow(loadProgress())
    private val customWordsFlow = MutableStateFlow(loadCustomWords())

    override fun observeUserProgress(userId: String): Flow<UserProgress?> = progressFlow.asStateFlow()

    override suspend fun ensureUserProgressExists(
        userId: String,
        rawDisplayName: String
    ): Result<Unit> = runCatching {
        if (progressFlow.value == null) {
            val safeName = rawDisplayName.trim().take(60).ifBlank { "Almanca Öğrencisi" }
            val created = UserProgress(
                id = userId,
                userId = userId,
                displayName = safeName,
                totalXp = 0L,
                streakDays = 0L,
                dailyXp = 0L,
                dailyGoalXp = 50L,
                hearts = 5L,
                lastPracticeDate = "",
                completedLessons = emptyList(),
                masteredWordIds = emptyList(),
                favoriteWordIds = emptyList(),
                createdAt = Timestamp.now(),
                updatedAt = Timestamp.now()
            )
            saveProgress(created)
        }
    }

    override suspend fun recordLessonCompletion(
        userId: String,
        current: UserProgress,
        lessonId: String,
        earnedXp: Int,
        practicedWordIds: List<String>,
        remainingHearts: Int
    ): Result<Unit> = runCatching {
        val today = currentIsoDate()
        val yesterday = yesterdayIsoDate()

        val newStreak = when (current.lastPracticeDate) {
            today -> current.streakDays.coerceAtLeast(1L)
            yesterday -> current.streakDays + 1L
            else -> 1L
        }
        val newDailyXp = if (current.lastPracticeDate == today) {
            (current.dailyXp + earnedXp).coerceAtMost(100000L)
        } else {
            earnedXp.toLong().coerceAtMost(100000L)
        }
        val newTotalXp = (current.totalXp + earnedXp).coerceAtMost(10000000L)
        val updatedLessons = (current.completedLessons + lessonId).distinct().take(100)
        val updatedMastered = (current.masteredWordIds + practicedWordIds).distinct().take(500)
        val safeHearts = remainingHearts.toLong().coerceIn(1L, 5L)

        val updated = current.copy(
            id = userId,
            userId = userId,
            totalXp = newTotalXp,
            streakDays = newStreak,
            dailyXp = newDailyXp,
            hearts = safeHearts,
            lastPracticeDate = today,
            completedLessons = updatedLessons,
            masteredWordIds = updatedMastered,
            updatedAt = Timestamp.now()
        )
        saveProgress(updated)
    }

    override suspend fun toggleFavoriteWord(
        userId: String,
        currentFavorites: List<String>,
        wordId: String
    ): Result<Unit> = runCatching {
        val current = progressFlow.value ?: UserProgress(id = userId, userId = userId)
        val updated = if (wordId in currentFavorites) {
            currentFavorites.filter { it != wordId }
        } else {
            (currentFavorites + wordId).distinct().take(500)
        }
        saveProgress(current.copy(favoriteWordIds = updated, updatedAt = Timestamp.now()))
    }

    override suspend fun updateProfileSettings(
        userId: String,
        displayName: String,
        dailyGoalXp: Long
    ): Result<Unit> = runCatching {
        val cleanName = displayName.trim().take(60)
        require(cleanName.isNotEmpty()) { "İsim boş bırakılamaz." }
        val safeGoal = dailyGoalXp.coerceIn(10L, 500L)
        val current = progressFlow.value ?: UserProgress(id = userId, userId = userId)
        saveProgress(
            current.copy(
                displayName = cleanName,
                dailyGoalXp = safeGoal,
                updatedAt = Timestamp.now()
            )
        )
    }

    override suspend fun refillHearts(userId: String): Result<Unit> = runCatching {
        val current = progressFlow.value ?: UserProgress(id = userId, userId = userId)
        saveProgress(current.copy(hearts = 5L, updatedAt = Timestamp.now()))
    }

    override fun observeCustomWords(userId: String): Flow<List<CustomWord>> =
        customWordsFlow.asStateFlow()

    override suspend fun addCustomWord(
        userId: String,
        german: String,
        article: String,
        turkish: String,
        turkishPronunciation: String,
        exampleGerman: String,
        unitNumber: Int
    ): Result<Unit> = runCatching {
        val cleanGerman = german.trim().take(80)
        val cleanTurkish = turkish.trim().take(80)
        val cleanPron = turkishPronunciation.trim().take(100)
        val cleanExample = exampleGerman.trim().take(160)
        val cleanArticle = if (article in listOf("", "der", "die", "das")) article else ""
        val safeUnit = unitNumber.toLong().coerceIn(1L, 8L)

        require(cleanGerman.isNotEmpty()) { "Almanca kelime boş olamaz." }
        require(cleanTurkish.isNotEmpty()) { "Türkçe anlam boş olamaz." }
        require(cleanPron.isNotEmpty()) { "Türkçe telaffuz boş olamaz." }

        val now = Timestamp.now()
        val newWord = CustomWord(
            id = UUID.randomUUID().toString(),
            userId = userId,
            german = cleanGerman,
            article = cleanArticle,
            turkish = cleanTurkish,
            turkishPronunciation = cleanPron,
            exampleGerman = cleanExample,
            unitNumber = safeUnit,
            mastered = false,
            createdAt = now,
            updatedAt = now
        )
        saveCustomWords(listOf(newWord) + customWordsFlow.value)
    }

    override suspend fun toggleCustomWordMastered(
        userId: String,
        wordId: String,
        mastered: Boolean
    ): Result<Unit> = runCatching {
        require(wordId.isNotBlank()) { "Kelime kimliği boş olamaz." }
        val updated = customWordsFlow.value.map { word ->
            if (word.id == wordId) word.copy(mastered = mastered, updatedAt = Timestamp.now())
            else word
        }
        saveCustomWords(updated)
    }

    override suspend fun deleteCustomWord(userId: String, wordId: String): Result<Unit> =
        runCatching {
            require(wordId.isNotBlank()) { "Kelime kimliği boş olamaz." }
            saveCustomWords(customWordsFlow.value.filterNot { it.id == wordId })
        }

    private fun saveProgress(progress: UserProgress) {
        val json = JSONObject().apply {
            put("id", progress.id)
            put("userId", progress.userId)
            put("displayName", progress.displayName)
            put("totalXp", progress.totalXp)
            put("streakDays", progress.streakDays)
            put("dailyXp", progress.dailyXp)
            put("dailyGoalXp", progress.dailyGoalXp)
            put("hearts", progress.hearts)
            put("lastPracticeDate", progress.lastPracticeDate)
            put("completedLessons", JSONArray(progress.completedLessons))
            put("masteredWordIds", JSONArray(progress.masteredWordIds))
            put("favoriteWordIds", JSONArray(progress.favoriteWordIds))
        }
        prefs.edit().putString(KEY_PROGRESS, json.toString()).apply()
        progressFlow.value = progress
    }

    private fun loadProgress(): UserProgress? {
        val raw = prefs.getString(KEY_PROGRESS, null) ?: return null
        return runCatching {
            val json = JSONObject(raw)
            UserProgress(
                id = json.optString("id", LOCAL_USER_ID),
                userId = json.optString("userId", LOCAL_USER_ID),
                displayName = json.optString("displayName", "Almanca Öğrencisi"),
                totalXp = json.optLong("totalXp", 0L),
                streakDays = json.optLong("streakDays", 0L),
                dailyXp = json.optLong("dailyXp", 0L),
                dailyGoalXp = json.optLong("dailyGoalXp", 50L),
                hearts = json.optLong("hearts", 5L),
                lastPracticeDate = json.optString("lastPracticeDate", ""),
                completedLessons = json.optJSONArray("completedLessons").toStringList(),
                masteredWordIds = json.optJSONArray("masteredWordIds").toStringList(),
                favoriteWordIds = json.optJSONArray("favoriteWordIds").toStringList()
            )
        }.getOrNull()
    }

    private fun saveCustomWords(words: List<CustomWord>) {
        val array = JSONArray()
        words.forEach { word ->
            array.put(
                JSONObject().apply {
                    put("id", word.id)
                    put("userId", word.userId)
                    put("german", word.german)
                    put("article", word.article)
                    put("turkish", word.turkish)
                    put("turkishPronunciation", word.turkishPronunciation)
                    put("exampleGerman", word.exampleGerman)
                    put("unitNumber", word.unitNumber)
                    put("mastered", word.mastered)
                    put("createdAtSeconds", word.createdAt?.seconds ?: 0L)
                }
            )
        }
        prefs.edit().putString(KEY_CUSTOM_WORDS, array.toString()).apply()
        customWordsFlow.value = words
    }

    private fun loadCustomWords(): List<CustomWord> {
        val raw = prefs.getString(KEY_CUSTOM_WORDS, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList(array.length()) {
                for (i in 0 until array.length()) {
                    val obj = array.optJSONObject(i) ?: continue
                    val createdSec = obj.optLong("createdAtSeconds", 0L)
                    add(
                        CustomWord(
                            id = obj.optString("id", ""),
                            userId = obj.optString("userId", LOCAL_USER_ID),
                            german = obj.optString("german", ""),
                            article = obj.optString("article", ""),
                            turkish = obj.optString("turkish", ""),
                            turkishPronunciation = obj.optString("turkishPronunciation", ""),
                            exampleGerman = obj.optString("exampleGerman", ""),
                            unitNumber = obj.optLong("unitNumber", 1L),
                            mastered = obj.optBoolean("mastered", false),
                            createdAt = if (createdSec > 0L) Timestamp(createdSec, 0) else null
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        return buildList(length()) {
            for (i in 0 until length()) {
                val value = optString(i, "")
                if (value.isNotEmpty()) add(value)
            }
        }
    }

    private fun currentIsoDate(): String {
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return fmt.format(Date())
    }

    private fun yesterdayIsoDate(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return fmt.format(cal.time)
    }

    companion object {
        const val LOCAL_USER_ID = "local_offline_learner"
        private const val PREFS_FILE = "hallodeutsch_local_store"
        private const val KEY_PROGRESS = "user_progress_json"
        private const val KEY_CUSTOM_WORDS = "custom_words_json"
    }
}
