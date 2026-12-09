package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.Product
import com.example.ui.components.MoreOnTheWayCard
import com.example.ui.components.OrvaleFooter
import com.example.ui.components.ProductCard
import com.example.ui.components.SectionEyebrow
import com.example.ui.theme.LocalOrvaleColors

@Composable
fun ProductsScreen(
    products: List<Product>,
    widthSizeClass: WindowWidthSizeClass,
    onOpenProductDetail: (String) -> Unit,
    onNavigateHome: () -> Unit,
    onNavigateProducts: () -> Unit,
    onNavigateDownload: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    val isWide = widthSizeClass != WindowWidthSizeClass.Compact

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
                    SectionEyebrow(text = stringResource(R.string.products_eyebrow))
                    Text(
                        text = stringResource(R.string.products_page_title),
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                    Text(
                        text = stringResource(R.string.products_page_subtitle),
                        style = MaterialTheme.typography.bodyLarge,
                        color = orvaleColors.mutedForeground,
                        modifier = Modifier.padding(top = 14.dp),
                    )

                    Spacer(modifier = Modifier.height(28.dp))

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

        item {
            Spacer(modifier = Modifier.height(24.dp))
            OrvaleFooter(
                onNavigateHome = onNavigateHome,
                onNavigateProducts = onNavigateProducts,
                onNavigateDownload = onNavigateDownload,
            )
        }
    }
}
