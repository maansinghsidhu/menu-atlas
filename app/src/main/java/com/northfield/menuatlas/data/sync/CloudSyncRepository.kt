package com.northfield.menuatlas.data.sync

import android.annotation.SuppressLint
import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.northfield.menuatlas.BuildConfig
import com.northfield.menuatlas.data.local.AllergenProfileEntity
import com.northfield.menuatlas.data.local.DishJournalEntity
import com.northfield.menuatlas.data.local.SavedMenuScanEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

data class CloudSyncUiState(
    val isFirebaseReady: Boolean = false,
    val signedInEmail: String? = null,
    val signedInUid: String? = null,
    val isSyncing: Boolean = false,
    val lastSyncedEpochMs: Long = 0L,
    val syncStatusMessage: String? = null,
)

class CloudSyncRepository(
    private val context: Context,
) {
    private val stateFlow = MutableStateFlow(CloudSyncUiState())
    val syncState: StateFlow<CloudSyncUiState> = stateFlow.asStateFlow()

    fun refreshSessionState(lastSyncedEpochMs: Long = stateFlow.value.lastSyncedEpochMs) {
        val ready = runCatching { FirebaseApp.getApps(context).isNotEmpty() }.getOrDefault(false)
        if (!ready) {
            stateFlow.update {
                it.copy(
                    isFirebaseReady = false,
                    signedInEmail = null,
                    signedInUid = null,
                    lastSyncedEpochMs = lastSyncedEpochMs,
                )
            }
            return
        }
        val auth = tenantAuthOrNull()
        val user = auth?.currentUser
        stateFlow.update {
            it.copy(
                isFirebaseReady = true,
                signedInEmail = user?.email,
                signedInUid = user?.uid,
                lastSyncedEpochMs = lastSyncedEpochMs,
            )
        }
    }

    @SuppressLint("DiscouragedApi")
    suspend fun signInWithGoogle(activityContext: Context): Result<String> = withContext(Dispatchers.IO) {
        val ready = runCatching { FirebaseApp.getApps(context).isNotEmpty() }.getOrDefault(false)
        if (!ready) {
            val msg = "Cloud sync paused (offline or unprovisioned preview)."
            stateFlow.update { it.copy(syncStatusMessage = msg) }
            return@withContext Result.failure(IllegalStateException(msg))
        }

        val webClientResId = context.resources.getIdentifier(
            "default_web_client_id",
            "string",
            context.packageName,
        )
        val serverClientId = if (webClientResId != 0) context.getString(webClientResId) else ""
        if (serverClientId.isBlank()) {
            val msg = "Google OAuth client ID pending console provisioning; local mode active."
            stateFlow.update { it.copy(syncStatusMessage = msg) }
            return@withContext Result.failure(IllegalStateException(msg))
        }

        return@withContext runCatching {
            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false)
                .setServerClientId(serverClientId)
                .build()
            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()
            val credentialManager = CredentialManager.create(activityContext)
            val result = credentialManager.getCredential(activityContext, request)
            val credential = result.credential
            if (credential is CustomCredential &&
                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
            ) {
                val googleCred = GoogleIdTokenCredential.createFrom(credential.data)
                val firebaseCred = GoogleAuthProvider.getCredential(googleCred.idToken, null)
                val auth = tenantAuthOrNull()
                    ?: error("FirebaseAuth unavailable")
                val authResult = auth.signInWithCredential(firebaseCred).await()
                val email = authResult.user?.email ?: googleCred.id
                stateFlow.update {
                    it.copy(
                        isFirebaseReady = true,
                        signedInEmail = email,
                        signedInUid = authResult.user?.uid,
                        syncStatusMessage = null,
                    )
                }
                email
            } else {
                error("Unsupported credential type")
            }
        }.onFailure { err ->
            stateFlow.update { it.copy(syncStatusMessage = err.localizedMessage) }
        }
    }

    fun signOut() {
        tenantAuthOrNull()?.signOut()
        stateFlow.update {
            it.copy(
                signedInEmail = null,
                signedInUid = null,
                syncStatusMessage = null,
            )
        }
    }

    suspend fun syncRecords(
        profiles: List<AllergenProfileEntity>,
        scans: List<SavedMenuScanEntity>,
        journal: List<DishJournalEntity>,
        targetLanguageCode: String,
    ): Result<Long> = withContext(Dispatchers.IO) {
        val auth = tenantAuthOrNull()
        val uid = auth?.currentUser?.uid
        val db = namedFirestoreOrNull()
        if (auth == null || uid == null || db == null) {
            val msg = "Sign in to sync profiles across devices."
            stateFlow.update { it.copy(syncStatusMessage = msg) }
            return@withContext Result.failure(IllegalStateException(msg))
        }

        stateFlow.update { it.copy(isSyncing = true, syncStatusMessage = null) }
        return@withContext runCatching {
            val userDoc = db.collection("users").document(uid)
            val now = System.currentTimeMillis()

            profiles.forEach { profile ->
                userDoc.collection("records")
                    .document("allergen_profiles")
                    .collection("items")
                    .document(profile.id)
                    .set(
                        mapOf(
                            "id" to profile.id,
                            "name" to profile.name,
                            "isActive" to profile.isActive,
                            "activeAllergensCsv" to profile.activeAllergensCsv,
                            "customTriggersCsv" to profile.customTriggersCsv,
                            "targetLanguageCode" to profile.targetLanguageCode,
                            "updatedAtEpochMs" to profile.updatedAtEpochMs,
                        ),
                    ).await()
            }

            scans.take(25).forEach { scan ->
                userDoc.collection("records")
                    .document("saved_menus")
                    .collection("items")
                    .document(scan.id)
                    .set(
                        mapOf(
                            "id" to scan.id,
                            "restaurantName" to scan.restaurantName,
                            "highestRisk" to scan.highestRisk,
                            "usedAiDecoder" to scan.usedAiDecoder,
                            "createdAtEpochMs" to scan.createdAtEpochMs,
                        ),
                    ).await()
            }

            journal.take(50).forEach { entry ->
                userDoc.collection("records")
                    .document("chef_cards")
                    .collection("items")
                    .document(entry.id)
                    .set(
                        mapOf(
                            "id" to entry.id,
                            "dishName" to entry.dishName,
                            "restaurantName" to entry.restaurantName,
                            "safetyVerdict" to entry.safetyVerdict,
                            "notes" to entry.notes,
                            "createdAtEpochMs" to entry.createdAtEpochMs,
                        ),
                    ).await()
            }

            userDoc.collection("preferences")
                .document("atlas")
                .set(
                    mapOf(
                        "targetLanguageCode" to targetLanguageCode,
                        "lastSyncedEpochMs" to now,
                    ),
                ).await()

            stateFlow.update {
                it.copy(
                    isSyncing = false,
                    lastSyncedEpochMs = now,
                    syncStatusMessage = null,
                )
            }
            now
        }.onFailure { err ->
            stateFlow.update {
                it.copy(
                    isSyncing = false,
                    syncStatusMessage = err.localizedMessage ?: "Sync error",
                )
            }
        }
    }

    private fun tenantAuthOrNull(): FirebaseAuth? = runCatching {
        if (FirebaseApp.getApps(context).isEmpty()) return null
        FirebaseAuth.getInstance().apply {
            tenantId = BuildConfig.FIREBASE_TENANT_ID
        }
    }.getOrNull()

    private fun namedFirestoreOrNull(): FirebaseFirestore? = runCatching {
        if (FirebaseApp.getApps(context).isEmpty()) return null
        FirebaseFirestore.getInstance(
            FirebaseApp.getInstance(),
            BuildConfig.FIRESTORE_DATABASE_ID,
        )
    }.getOrNull()
}
