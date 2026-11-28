package com.example.data

import androidx.annotation.Keep
import androidx.compose.ui.graphics.Color
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

@Keep
@IgnoreExtraProperties
data class UserProgress(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Öğrenci",
    val totalXp: Long = 0L,
    val streakDays: Long = 0L,
    val dailyXp: Long = 0L,
    val dailyGoalXp: Long = 50L,
    val hearts: Long = 5L,
    val lastPracticeDate: String = "",
    val completedLessons: List<String> = emptyList(),
    val masteredWordIds: List<String> = emptyList(),
    val favoriteWordIds: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CustomWord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val german: String = "",
    val article: String = "",
    val turkish: String = "",
    val turkishPronunciation: String = "",
    val exampleGerman: String = "",
    val unitNumber: Long = 1L,
    val mastered: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class VocabWord(
    val id: String,
    val unitNumber: Int,
    val lessonId: String,
    val german: String,
    val article: String = "",
    val turkish: String,
    val turkishPronunciation: String,
    val pronunciationTip: String,
    val exampleGerman: String,
    val examplePronunciation: String,
    val exampleTurkish: String
) {
    val fullGerman: String
        get() = if (article.isNotBlank()) "$article $german" else german
}

data class Lesson(
    val id: String,
    val unitNumber: Int,
    val orderInUnit: Int,
    val title: String,
    val subtitle: String,
    val xpReward: Int = 25,
    val wordIds: List<String>
)

data class CurriculumUnit(
    val number: Int,
    val titleGerman: String,
    val titleTurkish: String,
    val grammarSummary: String,
    val pronunciationFocus: String,
    val primaryColor: Color,
    val shadowColor: Color,
    val lessons: List<Lesson>
)

data class PronunciationExample(
    val german: String,
    val turkishPronunciation: String,
    val turkishMeaning: String
)

data class PronunciationRule(
    val id: String,
    val pattern: String,
    val turkishSound: String,
    val title: String,
    val explanation: String,
    val examples: List<PronunciationExample>
)

sealed interface Exercise {
    val id: String
    val word: VocabWord

    /** Pick Turkish meaning given German word + Turkish pronunciation + audio */
    data class MultipleChoiceDeToTr(
        override val id: String,
        override val word: VocabWord,
        val options: List<String>,
        val correctOption: String
    ) : Exercise

    /** Pick German word given Turkish phonetic pronunciation + meaning hint */
    data class PronunciationMatch(
        override val id: String,
        override val word: VocabWord,
        val options: List<VocabWord>,
        val correctWordId: String
    ) : Exercise

    /** Duolingo-style Tap the Pairs (4 German <-> 4 Turkish) */
    data class PairMatching(
        override val id: String,
        override val word: VocabWord,
        val pairs: List<VocabWord>,
        val shuffledGerman: List<VocabWord>,
        val shuffledTurkish: List<VocabWord>
    ) : Exercise

    /** Build the German sentence/phrase from scrambled word tiles */
    data class WordBankBuild(
        override val id: String,
        override val word: VocabWord,
        val promptTurkish: String,
        val targetTokens: List<String>,
        val availableTokens: List<String>,
        val pronunciationHint: String
    ) : Exercise
}
