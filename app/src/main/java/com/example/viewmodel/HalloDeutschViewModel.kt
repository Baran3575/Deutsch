package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CurriculumRepository
import com.example.data.CustomWord
import com.example.data.Exercise
import com.example.data.HalloDeutschRepository
import com.example.data.Lesson
import com.example.data.UiState
import com.example.data.UserProgress
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AnswerFeedback {
    NONE,
    CORRECT,
    INCORRECT
}

data class LessonSessionState(
    val lesson: Lesson,
    val queue: List<Exercise>,
    val currentIndex: Int = 0,
    val totalInitialCount: Int,
    val correctCount: Int = 0,
    val attemptCount: Int = 0,
    val hearts: Int = 5,
    val feedback: AnswerFeedback = AnswerFeedback.NONE,
    val feedbackCorrectAnswer: String = "",
    val feedbackPronunciation: String = "",
    val feedbackTip: String = "",
    val completed: Boolean = false,
    val earnedXp: Int = 0,
    val outOfHearts: Boolean = false
) {
    val currentExercise: Exercise?
        get() = queue.getOrNull(currentIndex)

    val progressFraction: Float
        get() = if (totalInitialCount == 0) 0f
        else (correctCount.toFloat() / totalInitialCount.toFloat()).coerceIn(0f, 1f)

    val accuracyPercent: Int
        get() = if (attemptCount == 0) 100
        else ((correctCount * 100) / attemptCount).coerceIn(0, 100)
}

class HalloDeutschViewModel(
    private val repository: HalloDeutschRepository,
    private val currentUserId: String,
    private val initialDisplayName: String
) : ViewModel() {

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _lessonSession = MutableStateFlow<LessonSessionState?>(null)
    val lessonSession: StateFlow<LessonSessionState?> = _lessonSession.asStateFlow()

    val userProgressState: StateFlow<UiState<UserProgress>> =
        repository.observeUserProgress(currentUserId)
            .map<UserProgress?, UiState<UserProgress>> { progress ->
                UiState.Success(
                    progress ?: UserProgress(
                        id = currentUserId,
                        userId = currentUserId,
                        displayName = initialDisplayName.ifBlank { "Almanca Öğrencisi" }
                    )
                )
            }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing user progress", rootError)
                emit(UiState.Error(rootError.message ?: "İlerleme verileri yüklenemedi."))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    val customWordsState: StateFlow<UiState<List<CustomWord>>> =
        repository.observeCustomWords(currentUserId)
            .map<List<CustomWord>, UiState<List<CustomWord>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing custom words", rootError)
                emit(UiState.Error(rootError.message ?: "Özel kelimeler yüklenemedi."))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = UiState.Loading
            )

    init {
        viewModelScope.launch {
            val result = repository.ensureUserProgressExists(currentUserId, initialDisplayName)
            result.onFailure {
                _statusMessage.value = "Profil senkronizasyonu başlatılamadı."
            }
        }
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    fun startLesson(lesson: Lesson) {
        val exercises = CurriculumRepository.generateExercisesForLesson(lesson)
        val currentHearts = (userProgressState.value as? UiState.Success)?.data?.hearts?.toInt()
            ?.coerceIn(1, 5) ?: 5
        _lessonSession.value = LessonSessionState(
            lesson = lesson,
            queue = exercises,
            currentIndex = 0,
            totalInitialCount = exercises.size,
            hearts = currentHearts
        )
    }

    fun exitLesson() {
        _lessonSession.value = null
    }

    fun submitAnswer(
        isCorrect: Boolean,
        correctAnswerLabel: String,
        pronunciationLabel: String,
        tipLabel: String
    ) {
        _lessonSession.update { session ->
            if (session == null || session.feedback != AnswerFeedback.NONE) return@update session
            val currentEx = session.currentExercise ?: return@update session

            if (isCorrect) {
                session.copy(
                    correctCount = session.correctCount + 1,
                    attemptCount = session.attemptCount + 1,
                    feedback = AnswerFeedback.CORRECT,
                    feedbackCorrectAnswer = correctAnswerLabel,
                    feedbackPronunciation = pronunciationLabel,
                    feedbackTip = tipLabel
                )
            } else {
                val nextHearts = (session.hearts - 1).coerceAtLeast(0)
                // Re-queue missed exercise at end of session so the learner practices it again
                val updatedQueue = session.queue + currentEx
                session.copy(
                    queue = updatedQueue,
                    attemptCount = session.attemptCount + 1,
                    hearts = nextHearts,
                    feedback = AnswerFeedback.INCORRECT,
                    feedbackCorrectAnswer = correctAnswerLabel,
                    feedbackPronunciation = pronunciationLabel,
                    feedbackTip = tipLabel,
                    outOfHearts = nextHearts == 0
                )
            }
        }
    }

    fun advanceLesson() {
        val session = _lessonSession.value ?: return
        if (session.outOfHearts) {
            _lessonSession.value = null
            return
        }
        val nextIndex = session.currentIndex + 1
        if (nextIndex >= session.queue.size) {
            val bonusXp = if (session.accuracyPercent >= 90) 10 else 0
            val totalEarned = session.lesson.xpReward + bonusXp
            _lessonSession.value = session.copy(
                completed = true,
                earnedXp = totalEarned,
                feedback = AnswerFeedback.NONE
            )
            persistLessonCompletion(session.lesson, totalEarned, session.hearts)
        } else {
            _lessonSession.value = session.copy(
                currentIndex = nextIndex,
                feedback = AnswerFeedback.NONE,
                feedbackCorrectAnswer = "",
                feedbackPronunciation = "",
                feedbackTip = ""
            )
        }
    }

    private fun persistLessonCompletion(lesson: Lesson, earnedXp: Int, remainingHearts: Int) {
        val currentProgress = (userProgressState.value as? UiState.Success)?.data
            ?: UserProgress(id = currentUserId, userId = currentUserId, displayName = initialDisplayName)
        viewModelScope.launch {
            val result = repository.recordLessonCompletion(
                userId = currentUserId,
                current = currentProgress,
                lessonId = lesson.id,
                earnedXp = earnedXp,
                practicedWordIds = lesson.wordIds,
                remainingHearts = remainingHearts
            )
            result.onFailure {
                _statusMessage.value = "Ders puanı kaydedilemedi. İnternet bağlantını kontrol et."
            }
        }
    }

    fun toggleFavoriteWord(wordId: String) {
        val currentFavorites = (userProgressState.value as? UiState.Success)?.data?.favoriteWordIds
            ?: emptyList()
        viewModelScope.launch {
            repository.toggleFavoriteWord(currentUserId, currentFavorites, wordId)
                .onFailure {
                    _statusMessage.value = "Favori güncellenemedi."
                }
        }
    }

    fun updateProfileSettings(displayName: String, dailyGoalXp: Long) {
        viewModelScope.launch {
            repository.updateProfileSettings(currentUserId, displayName, dailyGoalXp)
                .onSuccess {
                    _statusMessage.value = "Profil ve günlük hedef güncellendi!"
                }
                .onFailure { err ->
                    _statusMessage.value = err.message ?: "Ayarlar kaydedilemedi."
                }
        }
    }

    fun refillHearts() {
        viewModelScope.launch {
            repository.refillHearts(currentUserId)
                .onSuccess {
                    _statusMessage.value = "Canların tamamen yenilendi! ❤️"
                }
                .onFailure {
                    _statusMessage.value = "Canlar yenilenemedi."
                }
        }
    }

    fun addCustomWord(
        german: String,
        article: String,
        turkish: String,
        turkishPronunciation: String,
        exampleGerman: String,
        unitNumber: Int,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch {
            repository.addCustomWord(
                userId = currentUserId,
                german = german,
                article = article,
                turkish = turkish,
                turkishPronunciation = turkishPronunciation,
                exampleGerman = exampleGerman,
                unitNumber = unitNumber
            ).onSuccess {
                _statusMessage.value = "Yeni kelime kartı eklendi!"
                onSuccess()
            }.onFailure { err ->
                _statusMessage.value = err.message ?: "Kelime kartı eklenemedi."
            }
        }
    }

    fun toggleCustomWordMastered(wordId: String, currentMastered: Boolean) {
        viewModelScope.launch {
            repository.toggleCustomWordMastered(currentUserId, wordId, !currentMastered)
                .onFailure {
                    _statusMessage.value = "Kelime durumu güncellenemedi."
                }
        }
    }

    fun deleteCustomWord(wordId: String) {
        viewModelScope.launch {
            repository.deleteCustomWord(currentUserId, wordId)
                .onSuccess {
                    _statusMessage.value = "Kelime kartı silindi."
                }
                .onFailure {
                    _statusMessage.value = "Kelime kartı silinemedi."
                }
        }
    }

    private companion object {
        const val TAG = "HalloDeutschVM"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
