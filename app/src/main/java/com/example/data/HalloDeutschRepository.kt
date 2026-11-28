package com.example.data

import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class HalloDeutschRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) : HalloDeutschStore {

    private fun requireUserId(expectedUserId: String): String {
        val uid = auth.currentUser?.uid
            ?: throw IllegalStateException("Firestore erişimi için Google ile giriş yapılmalıdır.")
        check(uid == expectedUserId) { "Oturum değişti; farklı kullanıcıya yazma engellendi." }
        return uid
    }

    override fun observeUserProgress(userId: String): Flow<UserProgress?> = flow {
        val uid = requireUserId(userId)
        val path = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            UserProgress::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else {
                        null
                    }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    override suspend fun ensureUserProgressExists(userId: String, rawDisplayName: String): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId(userId)
            val docRef = db.collection("users").document(uid)
            val snapshot = docRef.get().await()
            if (!snapshot.exists()) {
                val safeName = rawDisplayName.trim().take(60).ifBlank { "Almanca Öğrencisi" }
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "totalXp" to 0L,
                    "streakDays" to 0L,
                    "dailyXp" to 0L,
                    "dailyGoalXp" to 50L,
                    "hearts" to 5L,
                    "lastPracticeDate" to "",
                    "completedLessons" to emptyList<String>(),
                    "masteredWordIds" to emptyList<String>(),
                    "favoriteWordIds" to emptyList<String>(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    override suspend fun recordLessonCompletion(
        userId: String,
        current: UserProgress,
        lessonId: String,
        earnedXp: Int,
        practicedWordIds: List<String>,
        remainingHearts: Int
    ): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId(userId)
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

            db.collection("users").document(uid).update(
                mapOf(
                    "totalXp" to newTotalXp,
                    "streakDays" to newStreak,
                    "dailyXp" to newDailyXp,
                    "hearts" to safeHearts,
                    "lastPracticeDate" to today,
                    "completedLessons" to updatedLessons,
                    "masteredWordIds" to updatedMastered,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    override suspend fun toggleFavoriteWord(
        userId: String,
        currentFavorites: List<String>,
        wordId: String
    ): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId(userId)
            val updated = if (wordId in currentFavorites) {
                currentFavorites.filter { it != wordId }
            } else {
                (currentFavorites + wordId).distinct().take(500)
            }
            db.collection("users").document(uid).update(
                mapOf(
                    "favoriteWordIds" to updated,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    override suspend fun updateProfileSettings(
        userId: String,
        displayName: String,
        dailyGoalXp: Long
    ): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId(userId)
            val cleanName = displayName.trim().take(60)
            require(cleanName.isNotEmpty()) { "İsim boş bırakılamaz." }
            val safeGoal = dailyGoalXp.coerceIn(10L, 500L)
            db.collection("users").document(uid).update(
                mapOf(
                    "displayName" to cleanName,
                    "dailyGoalXp" to safeGoal,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    override suspend fun refillHearts(userId: String): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId(userId)
            db.collection("users").document(uid).update(
                mapOf(
                    "hearts" to 5L,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    override fun observeCustomWords(userId: String): Flow<List<CustomWord>> = flow {
        val uid = requireUserId(userId)
        val path = "users/$uid/custom_words"
        emitAll(
            db.collection("users").document(uid).collection("custom_words")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CustomWord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt ?: Timestamp(0, 0) }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    override suspend fun addCustomWord(
        userId: String,
        german: String,
        article: String,
        turkish: String,
        turkishPronunciation: String,
        exampleGerman: String,
        unitNumber: Int
    ): Result<Unit> {
        var docPath = "users/$userId/custom_words"
        return try {
            val uid = requireUserId(userId)
            val cleanGerman = german.trim().take(80)
            val cleanTurkish = turkish.trim().take(80)
            val cleanPron = turkishPronunciation.trim().take(100)
            val cleanExample = exampleGerman.trim().take(160)
            val cleanArticle = if (article in listOf("", "der", "die", "das")) article else ""
            val safeUnit = unitNumber.toLong().coerceIn(1L, 8L)

            require(cleanGerman.isNotEmpty()) { "Almanca kelime boş olamaz." }
            require(cleanTurkish.isNotEmpty()) { "Türkçe anlam boş olamaz." }
            require(cleanPron.isNotEmpty()) { "Türkçe telaffuz boş olamaz." }

            val docRef = db.collection("users").document(uid).collection("custom_words").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "german" to cleanGerman,
                "article" to cleanArticle,
                "turkish" to cleanTurkish,
                "turkishPronunciation" to cleanPron,
                "exampleGerman" to cleanExample,
                "unitNumber" to safeUnit,
                "mastered" to false,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    override suspend fun toggleCustomWordMastered(
        userId: String,
        wordId: String,
        mastered: Boolean
    ): Result<Unit> {
        val path = "users/$userId/custom_words/$wordId"
        return try {
            val uid = requireUserId(userId)
            require(wordId.isNotBlank()) { "Kelime kimliği boş olamaz." }
            db.collection("users").document(uid)
                .collection("custom_words").document(wordId)
                .update(
                    mapOf(
                        "mastered" to mastered,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    override suspend fun deleteCustomWord(userId: String, wordId: String): Result<Unit> {
        val path = "users/$userId/custom_words/$wordId"
        return try {
            val uid = requireUserId(userId)
            require(wordId.isNotBlank()) { "Kelime kimliği boş olamaz." }
            db.collection("users").document(uid)
                .collection("custom_words").document(wordId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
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
}
