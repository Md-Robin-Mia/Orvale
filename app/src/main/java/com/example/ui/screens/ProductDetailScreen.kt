package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowOutward
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.Product
import com.example.model.ProductStatus
import com.example.ui.components.OrvaleFooter
import com.example.ui.components.PrimaryAccentButton
import com.example.ui.components.ProductLogo
import com.example.ui.components.ProductLogoSize
import com.example.ui.components.ProductStatusBadge
import com.example.ui.theme.LocalOrvaleColors

@Composable
fun ProductDetailScreen(
    product: Product?,
    widthSizeClass: WindowWidthSizeClass,
    onBackToProducts: () -> Unit,
    onOpenDownload: () -> Unit,
    onNavigateHome: () -> Unit,
    onNavigateProducts: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    val context = LocalContext.current
    val isWide = widthSizeClass != WindowWidthSizeClass.Compact

    LazyColumn(
        modifier = modifier.fillMaxSize(),
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 960.dp)
                        .fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onBackToProducts)
                            .padding(vertical = 8.dp, horizontal = 4.dp)
                            .testTag("back_to_products_button"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back_to_products),
                            tint = orvaleColors.mutedForeground,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = stringResource(R.string.cd_back_to_products).uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = orvaleColors.mutedForeground,
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (product == null) {
                        Text(
                            text = stringResource(R.string.product_not_found),
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    } else {
                        val onPrimaryAction = {
                            if (product.link.startsWith("/")) {
                                onOpenDownload()
                            } else if (product.link.isNotBlank()) {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(product.link))
                                context.startActivity(intent)
                            }
                        }

                        if (isWide) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(40.dp),
                                verticalAlignment = Alignment.Top,
                            ) {
                                ProductDetailBody(
                                    product = product,
                                    modifier = Modifier.weight(1.3f),
                                )
                                ProductDetailMetadataCard(
                                    product = product,
                                    onActionClick = onPrimaryAction,
                                    modifier = Modifier.weight(0.7f),
                                )
                            }
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(28.dp)) {
                                ProductDetailBody(product = product)
                                ProductDetailMetadataCard(
                                    product = product,
                                    onActionClick = onPrimaryAction,
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(32.dp))
            OrvaleFooter(
                onNavigateHome = onNavigateHome,
                onNavigateProducts = onNavigateProducts,
                onNavigateDownload = onOpenDownload,
            )
        }
    }
}

@Composable
private fun ProductDetailBody(
    product: Product,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    Column(modifier = modifier.fillMaxWidth()) {
        ProductStatusBadge(status = product.status)

        Spacer(modifier = Modifier.height(16.dp))
        ProductLogo(name = product.name, size = ProductLogoSize.LG)

        Text(
            text = product.tagline,
            style = MaterialTheme.typography.bodyLarge,
            color = orvaleColors.mutedForeground,
            modifier = Modifier.padding(top = 18.dp),
        )

        if (product.descriptionParagraphs.isNotEmpty()) {
            Column(
                modifier = Modifier.padding(top = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                product.descriptionParagraphs.forEach { paragraph ->
                    Text(
                        text = paragraph,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
                    )
                }
            }
        }

        if (product.highlights.isNotEmpty()) {
            Column(
                modifier = Modifier.padding(top = 24.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                product.highlights.forEach { highlight ->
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
                            text = highlight,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProductDetailMetadataCard(
    product: Product,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    val buttonLabel = if (product.status == ProductStatus.LIVE) {
        "Get ${product.name}"
    } else {
        "Learn more"
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, orvaleColors.border),
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            MetadataRow(
                label = stringResource(R.string.detail_status),
                value = product.status.label,
            )
            HorizontalDivider(
                color = orvaleColors.border,
                modifier = Modifier.padding(vertical = 12.dp),
            )
            MetadataRow(
                label = stringResource(R.string.detail_platform),
                value = product.platform.ifBlank { "Android" },
            )
            HorizontalDivider(
                color = orvaleColors.border,
                modifier = Modifier.padding(vertical = 12.dp),
            )
            MetadataRow(
                label = stringResource(R.string.detail_company),
                value = stringResource(R.string.detail_company_name),
            )

            Spacer(modifier = Modifier.height(22.dp))

            if (product.link.isNotBlank()) {
                PrimaryAccentButton(
                    text = buttonLabel,
                    onClick = onActionClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("product_detail_cta_button"),
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.ArrowOutward,
                            contentDescription = null,
                            tint = orvaleColors.onAccent,
                            modifier = Modifier.size(18.dp),
                        )
                    },
                )
            } else {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.secondary,
                ) {
                    Text(
                        text = stringResource(R.string.status_coming_soon).uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = orvaleColors.mutedForeground,
                        modifier = Modifier.padding(vertical = 12.dp, horizontal = 16.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun MetadataRow(
    label: String,
    value: String,
) {
    val orvaleColors = LocalOrvaleColors.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = orvaleColors.mutedForeground,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
