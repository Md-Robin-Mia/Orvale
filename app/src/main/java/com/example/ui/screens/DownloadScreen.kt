package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.OrvaleCatalog
import com.example.model.ApkVerificationState
import com.example.model.Release
import com.example.ui.components.OrvaleFooter
import com.example.ui.components.PrimaryAccentButton
import com.example.ui.components.SecondaryOutlineButton
import com.example.ui.components.SectionEyebrow
import com.example.ui.theme.LocalOrvaleColors

@Composable
fun DownloadScreen(
    releases: List<Release>,
    copiedReleaseId: String?,
    verificationState: ApkVerificationState,
    activeDialogRelease: Release?,
    widthSizeClass: WindowWidthSizeClass,
    onCopyChecksum: (String) -> Unit,
    onShowDownloadDialog: (Release) -> Unit,
    onDismissDownloadDialog: () -> Unit,
    onVerifyLocalApk: (Release, Uri) -> Unit,
    onClearVerification: () -> Unit,
    onNavigateHome: () -> Unit,
    onNavigateProducts: () -> Unit,
    onNavigateDownload: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    val context = LocalContext.current
    val isWide = widthSizeClass != WindowWidthSizeClass.Compact
    val current = releases.firstOrNull()

    var pendingVerifyRelease by remember { mutableStateOf<Release?>(null) }
    val apkPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri ->
        val targetRelease = pendingVerifyRelease
        if (uri != null && targetRelease != null) {
            onVerifyLocalApk(targetRelease, uri)
        }
    }

    val subtitleText = if (current != null) {
        val versionPart = current.versionLabel.ifBlank { "v${current.version}" }
        val variantPart = if (releases.size > 1) "Choose the variant for your device and " else ""
        "Current build $versionPart. ${variantPart}Check the checksum before you install."
    } else {
        "Builds will be listed here as soon as they are published."
    }

    if (activeDialogRelease != null) {
        AlertDialog(
            onDismissRequest = onDismissDownloadDialog,
            title = {
                Text(
                    text = stringResource(R.string.download_dialog_title, activeDialogRelease.fileName),
                    style = MaterialTheme.typography.titleLarge,
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = stringResource(
                            R.string.download_dialog_body,
                            activeDialogRelease.fileName,
                            activeDialogRelease.fileSize,
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.secondary,
                    ) {
                        Text(
                            text = activeDialogRelease.sha256,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSecondary,
                            modifier = Modifier.padding(10.dp),
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDismissDownloadDialog()
                        pendingVerifyRelease = activeDialogRelease
                        apkPickerLauncher.launch(
                            arrayOf("application/vnd.android.package-archive", "*/*"),
                        )
                    },
                ) {
                    Text(text = stringResource(R.string.verify_local_apk))
                }
            },
            dismissButton = {
                TextButton(onClick = onDismissDownloadDialog) {
                    Text(text = stringResource(R.string.close))
                }
            },
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 28.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 960.dp)
                        .fillMaxWidth(),
                ) {
                    SectionEyebrow(text = stringResource(R.string.download_eyebrow))
                    Text(
                        text = stringResource(R.string.download_title),
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                    Text(
                        text = subtitleText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = orvaleColors.mutedForeground,
                        modifier = Modifier.padding(top = 14.dp),
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, orvaleColors.border),
                    ) {
                        Column {
                            if (releases.isEmpty()) {
                                Text(
                                    text = "No APK builds have been published yet.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = orvaleColors.mutedForeground,
                                    modifier = Modifier.padding(24.dp),
                                )
                            } else {
                                releases.forEachIndexed { index, release ->
                                    if (index > 0) {
                                        HorizontalDivider(color = orvaleColors.border)
                                    }
                                    ReleaseRow(
                                        release = release,
                                        isCopied = copiedReleaseId == release.id,
                                        verificationState = verificationState,
                                        onCopyChecksum = {
                                            val clipboard = context.getSystemService(
                                                Context.CLIPBOARD_SERVICE,
                                            ) as? ClipboardManager
                                            clipboard?.setPrimaryClip(
                                                ClipData.newPlainText("SHA-256", release.sha256),
                                            )
                                            onCopyChecksum(release.id)
                                        },
                                        onDownloadClick = {
                                            if (release.downloadUrl.startsWith("http://") ||
                                                release.downloadUrl.startsWith("https://")
                                            ) {
                                                context.startActivity(
                                                    Intent(
                                                        Intent.ACTION_VIEW,
                                                        Uri.parse(release.downloadUrl),
                                                    ),
                                                )
                                            } else {
                                                onShowDownloadDialog(release)
                                            }
                                        },
                                        onVerifyApkClick = {
                                            onClearVerification()
                                            pendingVerifyRelease = release
                                            apkPickerLauncher.launch(
                                                arrayOf(
                                                    "application/vnd.android.package-archive",
                                                    "*/*",
                                                ),
                                            )
                                        },
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = stringResource(R.string.download_security_note),
                        style = MaterialTheme.typography.bodySmall,
                        color = orvaleColors.mutedForeground,
                        modifier = Modifier.padding(top = 14.dp),
                    )
                }
            }
        }

        item {
            HorizontalDivider(color = orvaleColors.border)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6f))
                    .padding(horizontal = 20.dp, vertical = 32.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .widthIn(max = 960.dp)
                        .fillMaxWidth(),
                ) {
                    InstallNotesSection(isWide = isWide)
                }
            }
        }

        item {
            OrvaleFooter(
                onNavigateHome = onNavigateHome,
                onNavigateProducts = onNavigateProducts,
                onNavigateDownload = onNavigateDownload,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReleaseRow(
    release: Release,
    isCopied: Boolean,
    verificationState: ApkVerificationState,
    onCopyChecksum: () -> Unit,
    onDownloadClick: () -> Unit,
    onVerifyApkClick: () -> Unit,
) {
    val orvaleColors = LocalOrvaleColors.current
    val versionText = release.versionLabel.ifBlank { "v${release.version}" }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = release.arch.displayLabel,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondary,
                    ) {
                        Text(
                            text = versionText,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        )
                    }
                }

                val metaText = buildString {
                    append(release.fileSize.ifBlank { "Size pending" })
                    if (!release.releaseDate.isNullOrBlank()) {
                        append(" · Released ${release.releaseDate}")
                    }
                }
                Text(
                    text = metaText,
                    style = MaterialTheme.typography.bodySmall,
                    color = orvaleColors.mutedForeground,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                SecondaryOutlineButton(
                    text = stringResource(R.string.verify_local_apk),
                    onClick = onVerifyApkClick,
                    modifier = Modifier.testTag("verify_local_apk_button"),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.VerifiedUser,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(16.dp),
                        )
                    },
                )
                PrimaryAccentButton(
                    text = stringResource(R.string.download_apk),
                    onClick = onDownloadClick,
                    modifier = Modifier.testTag("download_apk_button"),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Download,
                            contentDescription = null,
                            tint = orvaleColors.onAccent,
                            modifier = Modifier.size(18.dp),
                        )
                    },
                )
            }
        }

        // SHA-256 box
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = stringResource(R.string.sha256_label),
                    style = MaterialTheme.typography.labelSmall,
                    color = orvaleColors.mutedForeground,
                )
                Text(
                    text = release.sha256.ifBlank { "Published with the file" },
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                if (release.sha256.isNotBlank()) {
                    Box(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onCopyChecksum)
                            .padding(8.dp)
                            .testTag("copy_checksum_button"),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = if (isCopied) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                            contentDescription = stringResource(R.string.cd_copy_checksum),
                            tint = if (isCopied) orvaleColors.accentInk else orvaleColors.mutedForeground,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }
        }

        // Live APK Verification Result
        val belongsToRelease = when (verificationState) {
            ApkVerificationState.Idle -> false
            is ApkVerificationState.Verifying -> verificationState.releaseId == release.id
            is ApkVerificationState.Match -> verificationState.releaseId == release.id
            is ApkVerificationState.Mismatch -> verificationState.releaseId == release.id
            is ApkVerificationState.Error -> verificationState.releaseId == release.id
        }

        AnimatedVisibility(visible = belongsToRelease) {
            VerificationStatusBanner(verificationState = verificationState)
        }
    }
}

@Composable
private fun VerificationStatusBanner(verificationState: ApkVerificationState) {
    val orvaleColors = LocalOrvaleColors.current

    when (verificationState) {
        ApkVerificationState.Idle -> Unit
        is ApkVerificationState.Verifying -> {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.secondary,
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp,
                    )
                    Text(
                        text = stringResource(R.string.verifying_apk),
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }

        is ApkVerificationState.Match -> {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = orvaleColors.accent.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, orvaleColors.accent),
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.VerifiedUser,
                        contentDescription = null,
                        tint = orvaleColors.accentInk,
                        modifier = Modifier.size(18.dp),
                    )
                    Column {
                        Text(
                            text = stringResource(R.string.apk_verified_match),
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = verificationState.fileName,
                            style = MaterialTheme.typography.bodySmall,
                            color = orvaleColors.mutedForeground,
                        )
                    }
                }
            }
        }

        is ApkVerificationState.Mismatch -> {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.error.copy(alpha = 0.12f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.error),
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ErrorOutline,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(18.dp),
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = stringResource(R.string.apk_verified_mismatch),
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.error,
                        )
                        Text(
                            text = "${verificationState.fileName}: ${verificationState.computedSha256}",
                            fontFamily = FontFamily.Monospace,
                            fontSize = 10.sp,
                            color = orvaleColors.mutedForeground,
                        )
                    }
                }
            }
        }

        is ApkVerificationState.Error -> {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.error.copy(alpha = 0.12f),
            ) {
                Text(
                    text = verificationState.message,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(12.dp),
                )
            }
        }
    }
}

@Composable
private fun InstallNotesSection(isWide: Boolean) {
    val orvaleColors = LocalOrvaleColors.current
    if (isWide) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(40.dp),
        ) {
            CompatibilityColumn(modifier = Modifier.weight(1f))
            StepsColumn(modifier = Modifier.weight(1f))
        }
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(28.dp)) {
            CompatibilityColumn()
            StepsColumn()
        }
    }
}

@Composable
private fun CompatibilityColumn(modifier: Modifier = Modifier) {
    val orvaleColors = LocalOrvaleColors.current
    Column(modifier = modifier.fillMaxWidth()) {
        SectionEyebrow(text = stringResource(R.string.compat_eyebrow))
        Spacer(modifier = Modifier.height(14.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            OrvaleCatalog.compatibilityNotes.forEach { note ->
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 7.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(orvaleColors.accent),
                    )
                    Text(
                        text = note,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
                    )
                }
            }
        }
    }
}

@Composable
private fun StepsColumn(modifier: Modifier = Modifier) {
    val orvaleColors = LocalOrvaleColors.current
    Column(modifier = modifier.fillMaxWidth()) {
        SectionEyebrow(text = stringResource(R.string.install_steps_eyebrow))
        Spacer(modifier = Modifier.height(14.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OrvaleCatalog.installSteps.forEachIndexed { index, step ->
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = "0${index + 1}",
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = orvaleColors.mutedForeground,
                        modifier = Modifier.padding(top = 3.dp),
                    )
                    Text(
                        text = step,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
                    )
                }
            }
        }
    }
}
