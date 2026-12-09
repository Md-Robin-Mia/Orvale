package com.example.ui

import android.app.Application
import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.data.OrvaleCatalog
import com.example.data.ThemePreferences
import com.example.model.ApkVerificationState
import com.example.model.Product
import com.example.model.Release
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.security.MessageDigest

data class OrvaleUiState(
    val products: List<Product> = OrvaleCatalog.products,
    val releases: List<Release> = OrvaleCatalog.releases,
    val isDarkOverride: Boolean? = null,
    val copiedReleaseId: String? = null,
    val verificationState: ApkVerificationState = ApkVerificationState.Idle,
    val activeDownloadDialogRelease: Release? = null,
) {
    val featuredVersionLabel: String?
        get() = releases.firstOrNull()?.let { release ->
            release.versionLabel.ifBlank { "v${release.version}" }
        }
}

class OrvaleViewModel(application: Application) : AndroidViewModel(application) {

    private val themePreferences = ThemePreferences(application)

    private val copiedReleaseId = MutableStateFlow<String?>(null)
    private val verificationState = MutableStateFlow<ApkVerificationState>(ApkVerificationState.Idle)
    private val activeDownloadDialogRelease = MutableStateFlow<Release?>(null)

    val uiState: StateFlow<OrvaleUiState> = combine(
        themePreferences.isDarkTheme,
        copiedReleaseId,
        verificationState,
        activeDownloadDialogRelease,
    ) { isDarkOverride, copiedId, verifyState, dialogRelease ->
        OrvaleUiState(
            products = OrvaleCatalog.products,
            releases = OrvaleCatalog.releases,
            isDarkOverride = isDarkOverride,
            copiedReleaseId = copiedId,
            verificationState = verifyState,
            activeDownloadDialogRelease = dialogRelease,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = OrvaleUiState(),
    )

    fun toggleTheme(currentlyDark: Boolean) {
        viewModelScope.launch {
            themePreferences.setDarkTheme(!currentlyDark)
        }
    }

    fun markChecksumCopied(releaseId: String) {
        viewModelScope.launch {
            copiedReleaseId.value = releaseId
            delay(1_600)
            if (copiedReleaseId.value == releaseId) {
                copiedReleaseId.value = null
            }
        }
    }

    fun showDownloadDialog(release: Release) {
        activeDownloadDialogRelease.value = release
    }

    fun dismissDownloadDialog() {
        activeDownloadDialogRelease.value = null
    }

    fun verifyLocalApk(release: Release, uri: Uri) {
        val context = getApplication<Application>()
        verificationState.value = ApkVerificationState.Verifying(release.id)
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                computeSha256(context, uri)
            }
            verificationState.value = result.fold(
                onSuccess = { (digest, displayName) ->
                    if (digest.equals(release.sha256, ignoreCase = true)) {
                        ApkVerificationState.Match(
                            releaseId = release.id,
                            computedSha256 = digest,
                            fileName = displayName,
                        )
                    } else {
                        ApkVerificationState.Mismatch(
                            releaseId = release.id,
                            computedSha256 = digest,
                            expectedSha256 = release.sha256,
                            fileName = displayName,
                        )
                    }
                },
                onFailure = {
                    ApkVerificationState.Error(
                        releaseId = release.id,
                        message = context.getString(R.string.apk_verify_error),
                    )
                },
            )
        }
    }

    fun clearVerification() {
        verificationState.value = ApkVerificationState.Idle
    }

    private fun computeSha256(context: Context, uri: Uri): Result<Pair<String, String>> {
        return runCatching {
            val fileName = resolveFileName(context, uri) ?: "selected.apk"
            val digest = MessageDigest.getInstance("SHA-256")
            val input = context.contentResolver.openInputStream(uri)
                ?: error("Unable to open file stream")
            input.use { stream ->
                val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
                while (true) {
                    val bytesRead = stream.read(buffer)
                    if (bytesRead <= 0) break
                    digest.update(buffer, 0, bytesRead)
                }
            }
            val hex = digest.digest().joinToString(separator = "") { byte ->
                "%02X".format(byte)
            }
            hex to fileName
        }
    }

    private fun resolveFileName(context: Context, uri: Uri): String? {
        return context.contentResolver.query(
            uri,
            arrayOf(OpenableColumns.DISPLAY_NAME),
            null,
            null,
            null,
        )?.use { cursor ->
            if (cursor.moveToFirst()) {
                val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (index >= 0) cursor.getString(index) else null
            } else {
                null
            }
        }
    }
}
