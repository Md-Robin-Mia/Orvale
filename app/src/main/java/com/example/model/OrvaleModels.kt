package com.example.model

enum class ProductStatus(val label: String) {
    LIVE("Live"),
    BETA("Beta"),
    COMING_SOON("Coming soon"),
}

data class Product(
    val id: String,
    val name: String,
    val slug: String,
    val tagline: String,
    val descriptionParagraphs: List<String>,
    val highlights: List<String>,
    val platform: String,
    val status: ProductStatus,
    val link: String,
    val sortOrder: Int = 0,
    val isFeatured: Boolean = false,
)

enum class ReleaseArch(val displayLabel: String) {
    ARM64("ARM64 (64-bit)"),
    ARM32("ARM32 (32-bit)"),
    UNIVERSAL("Universal"),
}

data class Release(
    val id: String,
    val arch: ReleaseArch,
    val version: String,
    val versionLabel: String,
    val fileName: String,
    val fileSize: String,
    val sha256: String,
    val downloadUrl: String,
    val releaseDate: String? = null,
    val notes: List<String> = emptyList(),
    val isCurrent: Boolean = true,
)

data class CompanyValue(
    val title: String,
    val body: String,
)

enum class FeatureIcon {
    TV,
    PLAY_CIRCLE,
    STAR,
    SHIELD_CHECK,
}

data class FeatureItem(
    val icon: FeatureIcon,
    val title: String,
    val body: String,
)

enum class AudienceIcon {
    USER,
    TROPHY,
    GRADUATION_CAP,
    BRIEFCASE,
}

data class AudienceItem(
    val icon: AudienceIcon,
    val title: String,
    val body: String,
)

sealed interface ApkVerificationState {
    data object Idle : ApkVerificationState
    data class Verifying(val releaseId: String) : ApkVerificationState
    data class Match(
        val releaseId: String,
        val computedSha256: String,
        val fileName: String,
    ) : ApkVerificationState

    data class Mismatch(
        val releaseId: String,
        val computedSha256: String,
        val expectedSha256: String,
        val fileName: String,
    ) : ApkVerificationState

    data class Error(
        val releaseId: String,
        val message: String,
    ) : ApkVerificationState
}
