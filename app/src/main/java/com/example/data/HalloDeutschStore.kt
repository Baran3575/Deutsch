package com.example.data

import kotlinx.coroutines.flow.Flow

interface HalloDeutschStore {
    fun observeUserProgress(userId: String): Flow<UserProgress?>
    suspend fun ensureUserProgressExists(userId: String, rawDisplayName: String): Result<Unit>
    suspend fun recordLessonCompletion(
        userId: String,
        current: UserProgress,
        lessonId: String,
        earnedXp: Int,
        practicedWordIds: List<String>,
        remainingHearts: Int
    ): Result<Unit>

    suspend fun toggleFavoriteWord(
        userId: String,
        currentFavorites: List<String>,
        wordId: String
    ): Result<Unit>

    suspend fun updateProfileSettings(
        userId: String,
        displayName: String,
        dailyGoalXp: Long
    ): Result<Unit>

    suspend fun refillHearts(userId: String): Result<Unit>
    fun observeCustomWords(userId: String): Flow<List<CustomWord>>
    suspend fun addCustomWord(
        userId: String,
        german: String,
        article: String,
        turkish: String,
        turkishPronunciation: String,
        exampleGerman: String,
        unitNumber: Int
    ): Result<Unit>

    suspend fun toggleCustomWordMastered(
        userId: String,
        wordId: String,
        mastered: Boolean
    ): Result<Unit>

    suspend fun deleteCustomWord(userId: String, wordId: String): Result<Unit>
}
