package com.example.data

import com.example.model.AudienceIcon
import com.example.model.AudienceItem
import com.example.model.CompanyValue
import com.example.model.FeatureIcon
import com.example.model.FeatureItem
import com.example.model.Product
import com.example.model.ProductStatus
import com.example.model.Release
import com.example.model.ReleaseArch

object OrvaleCatalog {

    val products: List<Product> = listOf(
        Product(
            id = "orvale-play",
            name = "Orvale Play",
            slug = "orvale-play",
            tagline = "Live TV for Android. No sign-up, no subscription, no clutter.",
            descriptionParagraphs = listOf(
                "Open Orvale Play, pick a channel, and press play. Browse news, sports, movies and music in one focused Android app."
            ),
            highlights = listOf(
                "No sign-up required",
                "Simple one-tap playback",
                "Android 8.0 and newer",
            ),
            platform = "Android 8.0+",
            status = ProductStatus.LIVE,
            link = "/download",
            sortOrder = 0,
            isFeatured = true,
        )
    )

    val releases: List<Release> = listOf(
        Release(
            id = "orvale-play-latest",
            arch = ReleaseArch.UNIVERSAL,
            version = "latest",
            versionLabel = "Latest build",
            fileName = "OrvalePlay.apk",
            fileSize = "16.3 MB",
            sha256 = "B9B7AB7E5D59E9F0033628740CF757D3CFBAA8C765CC119D05AD0835CE579DAD",
            downloadUrl = "/orvale-play.apk",
        )
    )

    val companyValues: List<CompanyValue> = listOf(
        CompanyValue(
            title = "Small by design",
            body = "Each product does one job and does it without a learning curve.",
        ),
        CompanyValue(
            title = "No dark patterns",
            body = "No forced accounts, no hidden switches, no settings that fight you.",
        ),
        CompanyValue(
            title = "Built in-house",
            body = "Design, engineering and releases are handled by Orvale, end to end.",
        ),
    )

    val features: List<FeatureItem> = listOf(
        FeatureItem(
            icon = FeatureIcon.TV,
            title = "Channels by category",
            body = "Browse news, sports, movies and music in the in-app catalogue. Channels appear as they go live.",
        ),
        FeatureItem(
            icon = FeatureIcon.PLAY_CIRCLE,
            title = "A player that stays out of the way",
            body = "Full-screen playback with picture-in-picture, so you can keep watching while you use your phone.",
        ),
        FeatureItem(
            icon = FeatureIcon.STAR,
            title = "Favourites and recents",
            body = "Pin the channels you watch daily and jump straight back into the last one you opened.",
        ),
        FeatureItem(
            icon = FeatureIcon.SHIELD_CHECK,
            title = "Know what you install",
            body = "Every APK lists its size and SHA-256 checksum, so you can verify the file before it touches your phone.",
        ),
    )

    val audiences: List<AudienceItem> = listOf(
        AudienceItem(
            icon = AudienceIcon.USER,
            title = "Everyday viewers",
            body = "Open the app, tap a channel, start watching. No sign-up, no setup.",
        ),
        AudienceItem(
            icon = AudienceIcon.TROPHY,
            title = "Sports fans",
            body = "Keep live sports and match-day news one tap away from your home screen.",
        ),
        AudienceItem(
            icon = AudienceIcon.GRADUATION_CAP,
            title = "Students",
            body = "Catch news and entertainment on campus or hostel Wi-Fi without a subscription.",
        ),
        AudienceItem(
            icon = AudienceIcon.BRIEFCASE,
            title = "Business travellers",
            body = "Watch local news and business channels from wherever you happen to be.",
        ),
    )

    val compatibilityNotes: List<String> = listOf(
        "Android 8.0 (Oreo) or newer",
        "ARM64 phones and tablets",
        "ARM32 builds for older devices",
        "No sign-up needed to watch",
    )

    val installSteps: List<String> = listOf(
        "Download the build that matches your phone.",
        "Allow installs from your browser or file manager when Android asks.",
        "Open the app, choose a channel, and press play.",
    )

    val footerSpecs: List<String> = listOf(
        "Android 8.0 or newer",
        "ARM64 and ARM32 builds",
        "SHA-256 checksum on every APK",
        "Light and dark themes",
    )

    fun getProductBySlug(slug: String): Product? {
        return products.firstOrNull { it.slug == slug }
    }
}
