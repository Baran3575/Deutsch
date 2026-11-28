package com.example.data

import android.content.Context
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

/**
 * Safely resolves Firebase instances without throwing [IllegalStateException]
 * when an APK is built without google-services.json (e.g., CI builds where
 * GOOGLE_SERVICES_JSON_BASE64 is omitted).
 */
object FirebaseRuntime {
    private const val TAG = "FirebaseRuntime"

    fun ensureInitialized(context: Context): Boolean {
        val appContext = context.applicationContext ?: context
        return try {
            if (FirebaseApp.getApps(appContext).isNotEmpty()) {
                true
            } else {
                FirebaseApp.initializeApp(appContext) != null
            }
        } catch (t: Throwable) {
            Log.w(TAG, "FirebaseApp could not be initialized: ${t.message}")
            false
        }
    }

    fun authOrNull(context: Context): FirebaseAuth? {
        if (!ensureInitialized(context)) return null
        return try {
            Firebase.auth
        } catch (t: Throwable) {
            Log.w(TAG, "FirebaseAuth unavailable: ${t.message}")
            null
        }
    }

    fun firestoreOrNull(context: Context, databaseId: String): FirebaseFirestore? {
        if (!ensureInitialized(context)) return null
        return try {
            FirebaseFirestore.getInstance(databaseId)
        } catch (t: Throwable) {
            Log.w(TAG, "FirebaseFirestore unavailable: ${t.message}")
            null
        }
    }
}
