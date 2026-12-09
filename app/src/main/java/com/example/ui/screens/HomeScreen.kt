package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Tv
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.OrvaleCatalog
import com.example.model.AudienceIcon
import com.example.model.FeatureIcon
import com.example.model.Product
import com.example.ui.components.CircuitTracesBackground
import com.example.ui.components.DotMatrixBackground
import com.example.ui.components.MoreOnTheWayCard
import com.example.ui.components.OrvaleFooter
import com.example.ui.components.PlayHeroCard
import com.example.ui.components.PrimaryAccentButton
import com.example.ui.components.ProductCard
import com.example.ui.components.ProductLogo
import com.example.ui.components.ProductLogoSize
import com.example.ui.components.SecondaryOutlineButton
import com.example.ui.components.SectionEyebrow
import com.example.ui.theme.LocalOrvaleColors

@Composable
fun HomeScreen(
    products: List<Product>,
    featuredVersion: String?,
    widthSizeClass: WindowWidthSizeClass,
    onExploreProducts: () -> Unit,
    onOpenDownload: () -> Unit,
    onOpenProductDetail: (String) -> Unit,
    onNavigateHome: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isWide = widthSizeClass != WindowWidthSizeClass.Compact

    LazyColumn(
        modifier = modifier.fillMaxSize(),
    ) {
        item {
            CompanyHeroSection(
                isWide = isWide,
                onExploreProducts = onExploreProducts,
                onOpenDownload = onOpenDownload,
            )
        }
        item {
            ProductGridSection(
                products = products,
                isWide = isWide,
                onOpenProductDetail = onOpenProductDetail,
            )
        }
        item {
            ValuesRowSection(isWide = isWide)
        }
        item {
            PlaySpotlightSection(
                version = featuredVersion,
                isWide = isWide,
                onOpenDownload = onOpenDownload,
            )
        }
        item {
            FeatureGridSection(isWide = isWide)
        }
        item {
            AudienceStripSection(isWide = isWide)
        }
        item {
            CtaBandSection(
                isWide = isWide,
                onOpenDownload = onOpenDownload,
            )
        }
        item {
            OrvaleFooter(
                onNavigateHome = onNavigateHome,
                onNavigateProducts = onExploreProducts,
                onNavigateDownload = onOpenDownload,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CompanyHeroSection(
    isWide: Boolean,
    onExploreProducts: () -> Unit,
    onOpenDownload: () -> Unit,
) {
    val orvaleColors = LocalOrvaleColors.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 28.dp),
        contentAlignment = Alignment.Center,
    ) {
        if (isWide) {
            Row(
                modifier = Modifier
                    .widthIn(max = 960.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(36.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                HeroCopyColumn(
                    modifier = Modifier.weight(1.05f),
                    onExploreProducts = onExploreProducts,
                    onOpenDownload = onOpenDownload,
                )
                PlayHeroCard(modifier = Modifier.weight(0.95f))
            }
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(28.dp),
            ) {
                HeroCopyColumn(
                    onExploreProducts = onExploreProducts,
                    onOpenDownload = onOpenDownload,
                )
                PlayHeroCard(modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroCopyColumn(
    onExploreProducts: () -> Unit,
    onOpenDownload: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    Column(modifier = modifier) {
        SectionEyebrow(text = stringResource(R.string.hero_eyebrow))
        Text(
            text = stringResource(R.string.hero_title),
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(top = 12.dp),
        )
        Text(
            text = stringResource(R.string.hero_body),
            style = MaterialTheme.typography.bodyLarge,
            color = orvaleColors.mutedForeground,
            modifier = Modifier.padding(top = 16.dp),
        )
        FlowRow(
            modifier = Modifier.padding(top = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            PrimaryAccentButton(
                text = stringResource(R.string.hero_cta_explore),
                onClick = onExploreProducts,
                modifier = Modifier.testTag("hero_explore_products_button"),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = orvaleColors.onAccent,
                        modifier = Modifier.size(18.dp),
                    )
                },
            )
            SecondaryOutlineButton(
                text = stringResource(R.string.hero_cta_get_play),
                onClick = onOpenDownload,
                modifier = Modifier.testTag("hero_get_play_button"),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Download,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.size(18.dp),
                    )
                },
            )
        }
        Text(
            text = stringResource(R.string.hero_footnote),
            style = MaterialTheme.typography.bodySmall,
            color = orvaleColors.mutedForeground,
            modifier = Modifier.padding(top = 16.dp),
        )
    }
}

@Composable
private fun ProductGridSection(
    products: List<Product>,
    isWide: Boolean,
    onOpenProductDetail: (String) -> Unit,
) {
    val orvaleColors = LocalOrvaleColors.current
    HorizontalDivider(color = orvaleColors.border)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 960.dp)
                .fillMaxWidth(),
        ) {
            SectionEyebrow(text = stringResource(R.string.products_eyebrow))
            Text(
                text = stringResource(R.string.products_home_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 8.dp),
            )
            Text(
                text = stringResource(R.string.products_home_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = orvaleColors.mutedForeground,
                modifier = Modifier.padding(top = 8.dp),
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    products.forEach { product ->
                        ProductCard(
                            product = product,
                            onClick = { onOpenProductDetail(product.slug) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    if (products.size < 3) {
                        MoreOnTheWayCard(modifier = Modifier.weight(1f))
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    products.forEach { product ->
                        ProductCard(
                            product = product,
                            onClick = { onOpenProductDetail(product.slug) },
                        )
                    }
                    if (products.size < 3) {
                        MoreOnTheWayCard()
                    }
                }
            }
        }
    }
}

@Composable
private fun ValuesRowSection(isWide: Boolean) {
    val orvaleColors = LocalOrvaleColors.current
    HorizontalDivider(color = orvaleColors.border)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6f))
            .padding(horizontal = 20.dp, vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 960.dp)
                .fillMaxWidth(),
        ) {
            SectionEyebrow(text = stringResource(R.string.values_eyebrow))
            Text(
                text = stringResource(R.string.values_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 8.dp),
            )
            Spacer(modifier = Modifier.height(24.dp))

            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                ) {
                    OrvaleCatalog.companyValues.forEach { value ->
                        ValueColumn(title = value.title, body = value.body, modifier = Modifier.weight(1f))
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    OrvaleCatalog.companyValues.forEach { value ->
                        ValueColumn(title = value.title, body = value.body)
                    }
                }
            }
        }
    }
}

@Composable
private fun ValueColumn(
    title: String,
    body: String,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    Column(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(MaterialTheme.colorScheme.onBackground),
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(top = 12.dp),
        )
        Text(
            text = body,
            style = MaterialTheme.typography.bodyMedium,
            color = orvaleColors.mutedForeground,
            modifier = Modifier.padding(top = 6.dp),
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PlaySpotlightSection(
    version: String?,
    isWide: Boolean,
    onOpenDownload: () -> Unit,
) {
    val orvaleColors = LocalOrvaleColors.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 28.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 960.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(orvaleColors.ink),
        ) {
            CircuitTracesBackground(modifier = Modifier.matchParentSize())

            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 32.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                SectionEyebrow(text = stringResource(R.string.spotlight_eyebrow), onDark = true)
                ProductLogo(
                    name = stringResource(R.string.app_name) + " Play",
                    size = ProductLogoSize.MD,
                    onDark = true,
                )
                Text(
                    text = stringResource(R.string.spotlight_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = orvaleColors.onInk.copy(alpha = 0.65f),
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SpotlightChip(text = stringResource(R.string.spotlight_chip_no_signup))
                    SpotlightChip(text = stringResource(R.string.spotlight_chip_one_tap))
                    if (!version.isNullOrBlank()) {
                        SpotlightChip(text = version)
                    }
                }

                PrimaryAccentButton(
                    text = stringResource(R.string.download_for_android),
                    onClick = onOpenDownload,
                    modifier = Modifier.testTag("spotlight_download_button"),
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
    }
}

@Composable
private fun SpotlightChip(text: String) {
    val orvaleColors = LocalOrvaleColors.current
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelSmall,
        color = orvaleColors.onInk.copy(alpha = 0.65f),
        modifier = Modifier
            .clip(CircleShape)
            .border(1.dp, orvaleColors.onInk.copy(alpha = 0.16f), CircleShape)
            .padding(horizontal = 12.dp, vertical = 6.dp),
    )
}

@Composable
private fun FeatureGridSection(isWide: Boolean) {
    val orvaleColors = LocalOrvaleColors.current
    HorizontalDivider(color = orvaleColors.border)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6f))
            .padding(horizontal = 20.dp, vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 960.dp)
                .fillMaxWidth(),
        ) {
            SectionEyebrow(text = stringResource(R.string.features_eyebrow))
            Text(
                text = stringResource(R.string.features_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 8.dp),
            )
            Spacer(modifier = Modifier.height(24.dp))

            val chunked = OrvaleCatalog.features.chunked(if (isWide) 2 else 1)
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                chunked.forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        rowItems.forEach { feature ->
                            FeatureCard(
                                icon = feature.icon,
                                title = feature.title,
                                body = feature.body,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(
    icon: FeatureIcon,
    title: String,
    body: String,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    val vector = when (icon) {
        FeatureIcon.TV -> Icons.Rounded.Tv
        FeatureIcon.PLAY_CIRCLE -> Icons.Rounded.PlayCircle
        FeatureIcon.STAR -> Icons.Rounded.Star
        FeatureIcon.SHIELD_CHECK -> Icons.Rounded.VerifiedUser
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, orvaleColors.border),
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(orvaleColors.accent),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = vector,
                    contentDescription = null,
                    tint = orvaleColors.onAccent,
                    modifier = Modifier.size(20.dp),
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(top = 16.dp),
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = orvaleColors.mutedForeground,
                modifier = Modifier.padding(top = 6.dp),
            )
        }
    }
}

@Composable
private fun AudienceStripSection(isWide: Boolean) {
    val orvaleColors = LocalOrvaleColors.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 960.dp)
                .fillMaxWidth(),
        ) {
            SectionEyebrow(text = stringResource(R.string.audience_eyebrow))
            Text(
                text = stringResource(R.string.audience_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 8.dp),
            )
            Text(
                text = stringResource(R.string.audience_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = orvaleColors.mutedForeground,
                modifier = Modifier.padding(top = 8.dp),
            )
            Spacer(modifier = Modifier.height(24.dp))

            val chunked = OrvaleCatalog.audiences.chunked(if (isWide) 2 else 1)
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                chunked.forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(20.dp),
                    ) {
                        rowItems.forEach { item ->
                            val vector = when (item.icon) {
                                AudienceIcon.USER -> Icons.Rounded.Person
                                AudienceIcon.TROPHY -> Icons.Rounded.EmojiEvents
                                AudienceIcon.GRADUATION_CAP -> Icons.Rounded.School
                                AudienceIcon.BRIEFCASE -> Icons.Rounded.Work
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                HorizontalDivider(color = orvaleColors.border)
                                Icon(
                                    imageVector = vector,
                                    contentDescription = null,
                                    tint = orvaleColors.accentInk,
                                    modifier = Modifier
                                        .padding(top = 14.dp)
                                        .size(20.dp),
                                )
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.padding(top = 10.dp),
                                )
                                Text(
                                    text = item.body,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = orvaleColors.mutedForeground,
                                    modifier = Modifier.padding(top = 4.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CtaBandSection(
    isWide: Boolean,
    onOpenDownload: () -> Unit,
) {
    val orvaleColors = LocalOrvaleColors.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 960.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(orvaleColors.ink),
        ) {
            DotMatrixBackground(modifier = Modifier.matchParentSize())

            if (isWide) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 36.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CtaBandCopy(modifier = Modifier.weight(1f).padding(end = 24.dp))
                    PrimaryAccentButton(
                        text = stringResource(R.string.download_for_android),
                        onClick = onOpenDownload,
                        modifier = Modifier.testTag("cta_band_download_button"),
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
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 32.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                ) {
                    CtaBandCopy()
                    PrimaryAccentButton(
                        text = stringResource(R.string.download_for_android),
                        onClick = onOpenDownload,
                        modifier = Modifier.testTag("cta_band_download_button"),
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
        }
    }
}

@Composable
private fun CtaBandCopy(modifier: Modifier = Modifier) {
    val orvaleColors = LocalOrvaleColors.current
    Column(modifier = modifier) {
        SectionEyebrow(text = stringResource(R.string.cta_eyebrow), onDark = true)
        Text(
            text = stringResource(R.string.cta_title),
            style = MaterialTheme.typography.headlineLarge,
            color = orvaleColors.onInk,
            modifier = Modifier.padding(top = 10.dp),
        )
        Text(
            text = stringResource(R.string.cta_body),
            style = MaterialTheme.typography.bodyMedium,
            color = orvaleColors.onInk.copy(alpha = 0.65f),
            modifier = Modifier.padding(top = 10.dp),
        )
    }
}
