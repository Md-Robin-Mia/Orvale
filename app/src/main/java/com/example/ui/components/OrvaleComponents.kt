package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.ArrowOutward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.OrvaleCatalog
import com.example.model.Product
import com.example.model.ProductStatus
import com.example.ui.theme.InterTightFontFamily
import com.example.ui.theme.LocalOrvaleColors

enum class ProductLogoSize {
    SM,
    MD,
    LG,
}

@Composable
fun OrvaleBrandLogo(
    modifier: Modifier = Modifier,
    onDark: Boolean = false,
) {
    val orvaleColors = LocalOrvaleColors.current
    val textColor = if (onDark) orvaleColors.onInk else MaterialTheme.colorScheme.onBackground

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(id = R.drawable.orvale_play_icon),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(3.dp),
            )
        }
        Text(
            text = stringResource(R.string.app_name),
            fontFamily = InterTightFontFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 17.sp,
            letterSpacing = (-0.6).sp,
            color = textColor,
        )
    }
}

@Composable
fun OrvaleMark(
    size: Dp,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    val orvaleColors = LocalOrvaleColors.current
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(percent = 26))
            .background(Color.White)
            .border(1.dp, orvaleColors.border.copy(alpha = 0.6f), RoundedCornerShape(percent = 26)),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(id = R.drawable.orvale_play_icon),
            contentDescription = contentDescription,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .padding(size * 0.14f),
        )
    }
}

@Composable
fun ProductLogo(
    name: String,
    size: ProductLogoSize = ProductLogoSize.MD,
    onDark: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    val (markSize, fontSize) = when (size) {
        ProductLogoSize.SM -> 28.dp to 16.sp
        ProductLogoSize.MD -> 40.dp to 20.sp
        ProductLogoSize.LG -> 52.dp to 28.sp
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        OrvaleMark(size = markSize)
        Text(
            text = name,
            fontFamily = InterTightFontFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = fontSize,
            letterSpacing = (-0.6).sp,
            color = if (onDark) orvaleColors.onInk else MaterialTheme.colorScheme.onBackground,
        )
    }
}

@Composable
fun ProductStatusBadge(
    status: ProductStatus,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current
    val (bgColor, textColor, border) = when (status) {
        ProductStatus.LIVE -> Triple(orvaleColors.accent, orvaleColors.onAccent, null)
        ProductStatus.BETA -> Triple(
            MaterialTheme.colorScheme.secondary,
            MaterialTheme.colorScheme.onSecondary,
            null,
        )
        ProductStatus.COMING_SOON -> Triple(
            Color.Transparent,
            orvaleColors.mutedForeground,
            BorderStroke(1.dp, orvaleColors.border),
        )
    }

    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = bgColor,
        border = border,
    ) {
        Text(
            text = status.label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
        )
    }
}

@Composable
fun ProductCard(
    product: Product,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("product_card_${product.slug}"),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, orvaleColors.border),
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                ProductLogo(name = product.name, size = ProductLogoSize.SM)
                ProductStatusBadge(status = product.status)
            }

            Text(
                text = product.tagline,
                style = MaterialTheme.typography.bodyMedium,
                color = orvaleColors.mutedForeground,
                modifier = Modifier.padding(top = 14.dp),
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = product.platform.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = orvaleColors.mutedForeground,
                )
                Icon(
                    imageVector = Icons.Rounded.ArrowOutward,
                    contentDescription = stringResource(R.string.cd_open_product),
                    tint = orvaleColors.mutedForeground,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

@Composable
fun MoreOnTheWayCard(modifier: Modifier = Modifier) {
    val orvaleColors = LocalOrvaleColors.current
    val dashColor = orvaleColors.border

    Box(
        modifier = modifier
            .fillMaxWidth()
            .drawBehind {
                drawRoundRect(
                    color = dashColor,
                    cornerRadius = CornerRadius(16.dp.toPx(), 16.dp.toPx()),
                    style = Stroke(
                        width = 1.5.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f), 0f),
                    ),
                )
            }
            .padding(24.dp),
    ) {
        Column(verticalArrangement = Arrangement.Center) {
            Text(
                text = stringResource(R.string.more_on_the_way_title),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = stringResource(R.string.more_on_the_way_body),
                style = MaterialTheme.typography.bodyMedium,
                color = orvaleColors.mutedForeground,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
    }
}

@Composable
fun CircuitTracesBackground(modifier: Modifier = Modifier) {
    val orvaleColors = LocalOrvaleColors.current
    val accent = orvaleColors.heroLime

    Canvas(modifier = modifier.fillMaxSize()) {
        val sx = size.width / 420f
        val sy = size.height / 420f
        val strokeScale = minOf(sx, sy).coerceAtLeast(0.6f)

        val primaryTrace = Path().apply {
            moveTo(-30f * sx, 300f * sy)
            lineTo(70f * sx, 300f * sy)
            quadraticTo(94f * sx, 300f * sy, 94f * sx, 276f * sy)
            lineTo(94f * sx, 120f * sy)
            quadraticTo(94f * sx, 96f * sy, 118f * sx, 96f * sy)
            lineTo(250f * sx, 96f * sy)
        }
        drawPath(
            path = primaryTrace,
            color = accent.copy(alpha = 0.55f),
            style = Stroke(width = 2.dp.toPx() * strokeScale, cap = StrokeCap.Round),
        )

        val secondaryTrace = Path().apply {
            moveTo(-30f * sx, 340f * sy)
            lineTo(40f * sx, 340f * sy)
            moveTo(300f * sx, 420f * sy)
            lineTo(300f * sx, 350f * sy)
            quadraticTo(300f * sx, 332f * sy, 318f * sx, 332f * sy)
            lineTo(430f * sx, 332f * sy)
        }
        drawPath(
            path = secondaryTrace,
            color = accent.copy(alpha = 0.28f),
            style = Stroke(width = 1.2.dp.toPx() * strokeScale, cap = StrokeCap.Round),
        )

        val whiteTrace = Path().apply {
            moveTo(-30f * sx, 322f * sy)
            lineTo(60f * sx, 322f * sy)
            quadraticTo(100f * sx, 322f * sy, 100f * sx, 282f * sy)
            lineTo(100f * sx, 140f * sy)
            quadraticTo(100f * sx, 100f * sy, 140f * sx, 100f * sy)
            lineTo(262f * sx, 100f * sy)
            moveTo(-30f * sx, 360f * sy)
            lineTo(30f * sx, 360f * sy)
        }
        drawPath(
            path = whiteTrace,
            color = Color.White.copy(alpha = 0.1f),
            style = Stroke(width = 1.2.dp.toPx() * strokeScale, cap = StrokeCap.Round),
        )

        drawCircle(
            color = accent,
            radius = 4.5f * strokeScale,
            center = Offset(250f * sx, 96f * sy),
        )
        drawCircle(
            color = accent.copy(alpha = 0.6f),
            radius = 3.5f * strokeScale,
            center = Offset(318f * sx, 332f * sy),
        )
    }
}

@Composable
fun DotMatrixBackground(modifier: Modifier = Modifier) {
    val accent = LocalOrvaleColors.current.heroLime
    Canvas(modifier = modifier.fillMaxSize()) {
        val spacing = 22.dp.toPx()
        val radius = 1.dp.toPx()
        var x = spacing / 2f
        while (x < size.width) {
            var y = spacing / 2f
            while (y < size.height) {
                drawCircle(
                    color = accent.copy(alpha = 0.16f),
                    radius = radius,
                    center = Offset(x, y),
                )
                y += spacing
            }
            x += spacing
        }
    }
}

@Composable
fun PlayHeroCard(modifier: Modifier = Modifier) {
    val orvaleColors = LocalOrvaleColors.current
    val infiniteTransition = rememberInfiniteTransition(label = "orvale_hero_anim")

    val prismRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "prism_rotation",
    )

    val auraScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "aura_scale",
    )

    val eqHeights = listOf(7f, 15f, 10f, 19f)
    val eqDelays = listOf(100, 350, 200, 550)
    val eqScales = eqDelays.map { delayMs ->
        infiniteTransition.animateFloat(
            initialValue = 1f,
            targetValue = 0.55f,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = 1200,
                    delayMillis = delayMs,
                    easing = FastOutSlowInEasing,
                ),
                repeatMode = RepeatMode.Reverse,
            ),
            label = "eq_$delayMs",
        )
    }

    Box(
        modifier = modifier
            .widthIn(max = 420.dp)
            .fillMaxWidth()
            .aspectRatio(1.1f)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.background)
            .border(1.dp, orvaleColors.border.copy(alpha = 0.5f), RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(20.dp),
        ) {
            Box(
                modifier = Modifier.size(width = 186.dp, height = 152.dp),
                contentAlignment = Alignment.Center,
            ) {
                // Soft pulsing radial aura + rotating hexagonal prism
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val auraRadius = 86.dp.toPx() * auraScale
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                orvaleColors.heroBlue.copy(alpha = 0.22f),
                                orvaleColors.heroLime.copy(alpha = 0.12f),
                                Color.Transparent,
                            ),
                            center = center,
                            radius = auraRadius,
                        ),
                        radius = auraRadius,
                        center = center,
                    )

                    val prismSize = 124.dp.toPx()
                    val left = center.x - prismSize / 2f
                    val top = center.y - prismSize / 2f
                    fun px(v: Float) = left + (v / 100f) * prismSize
                    fun py(v: Float) = top + (v / 100f) * prismSize

                    rotate(degrees = prismRotation, pivot = center) {
                        val outerHex = Path().apply {
                            moveTo(px(50f), py(3f))
                            lineTo(px(90f), py(26f))
                            lineTo(px(90f), py(74f))
                            lineTo(px(50f), py(97f))
                            lineTo(px(10f), py(74f))
                            lineTo(px(10f), py(26f))
                            close()
                        }
                        drawPath(
                            path = outerHex,
                            color = orvaleColors.heroBlue.copy(alpha = 0.75f),
                            style = Stroke(width = 1.4.dp.toPx()),
                        )

                        val innerHex = Path().apply {
                            moveTo(px(50f), py(12f))
                            lineTo(px(82f), py(30f))
                            lineTo(px(82f), py(70f))
                            lineTo(px(50f), py(88f))
                            lineTo(px(18f), py(70f))
                            lineTo(px(18f), py(30f))
                            close()
                        }
                        drawPath(
                            path = innerHex,
                            color = orvaleColors.heroLime.copy(alpha = 0.58f),
                            style = Stroke(width = 1.4.dp.toPx()),
                        )

                        val facets = Path().apply {
                            moveTo(px(10f), py(26f))
                            lineTo(px(50f), py(50f))
                            lineTo(px(90f), py(26f))
                            moveTo(px(50f), py(50f))
                            lineTo(px(50f), py(97f))
                            moveTo(px(18f), py(70f))
                            lineTo(px(50f), py(50f))
                            lineTo(px(82f), py(70f))
                        }
                        drawPath(
                            path = facets,
                            color = orvaleColors.heroLightBlue.copy(alpha = 0.42f),
                            style = Stroke(width = 1.2.dp.toPx()),
                        )
                    }
                }

                // Left equalizer
                Row(
                    modifier = Modifier.align(Alignment.CenterStart),
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    eqHeights.forEachIndexed { idx, baseHeight ->
                        val scale by eqScales[idx]
                        Box(
                            modifier = Modifier
                                .width(2.5.dp)
                                .height((baseHeight * scale).dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(orvaleColors.heroLime.copy(alpha = 0.65f + 0.35f * scale)),
                        )
                    }
                }

                // Center Orvale Play mark
                Image(
                    painter = painterResource(id = R.drawable.orvale_play_icon),
                    contentDescription = stringResource(R.string.cd_orvale_play_mark),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(width = 112.dp, height = 80.dp),
                )

                // Right equalizer
                Row(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    eqHeights.forEachIndexed { idx, baseHeight ->
                        val scale by eqScales[idx]
                        Box(
                            modifier = Modifier
                                .width(2.5.dp)
                                .height((baseHeight * scale).dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(orvaleColors.heroLime.copy(alpha = 0.65f + 0.35f * scale)),
                        )
                    }
                }
            }

            // "Now playing" pill badge
            Row(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(orvaleColors.pillTop, orvaleColors.pillBottom),
                        ),
                    )
                    .border(1.dp, orvaleColors.pillBorder, CircleShape)
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(orvaleColors.heroLime),
                )
                Text(
                    text = stringResource(R.string.now_playing),
                    fontFamily = InterTightFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = orvaleColors.pillText,
                )
            }
        }
    }
}

@Composable
fun SectionEyebrow(
    text: String,
    modifier: Modifier = Modifier,
    onDark: Boolean = false,
) {
    val orvaleColors = LocalOrvaleColors.current
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelMedium,
        color = if (onDark) orvaleColors.heroLime else orvaleColors.accentInk,
        modifier = modifier,
    )
}

@Composable
fun PrimaryAccentButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
) {
    val orvaleColors = LocalOrvaleColors.current
    Surface(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        color = orvaleColors.accent,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        ) {
            leadingIcon?.invoke()
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = orvaleColors.onAccent,
            )
            trailingIcon?.invoke()
        }
    }
}

@Composable
fun SecondaryOutlineButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val orvaleColors = LocalOrvaleColors.current
    Surface(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, orvaleColors.border),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        ) {
            leadingIcon?.invoke()
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OrvaleFooter(
    onNavigateHome: () -> Unit,
    onNavigateProducts: () -> Unit,
    onNavigateDownload: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val orvaleColors = LocalOrvaleColors.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(orvaleColors.ink)
            .padding(horizontal = 20.dp, vertical = 36.dp),
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 960.dp)
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally),
        ) {
            OrvaleBrandLogo(onDark = true)
            Text(
                text = stringResource(R.string.footer_description),
                style = MaterialTheme.typography.bodyMedium,
                color = orvaleColors.onInk.copy(alpha = 0.6f),
                modifier = Modifier.padding(top = 12.dp),
            )

            Spacer(modifier = Modifier.height(28.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(48.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "PRODUCT",
                        style = MaterialTheme.typography.labelSmall,
                        color = orvaleColors.onInk.copy(alpha = 0.45f),
                    )
                    FooterLink(label = stringResource(R.string.nav_home), onClick = onNavigateHome)
                    FooterLink(label = stringResource(R.string.nav_products), onClick = onNavigateProducts)
                    FooterLink(label = stringResource(R.string.download_title), onClick = onNavigateDownload)
                }

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "INSTALL",
                        style = MaterialTheme.typography.labelSmall,
                        color = orvaleColors.onInk.copy(alpha = 0.45f),
                    )
                    OrvaleCatalog.footerSpecs.forEach { spec ->
                        Text(
                            text = spec,
                            style = MaterialTheme.typography.bodyMedium,
                            color = orvaleColors.onInk.copy(alpha = 0.7f),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(orvaleColors.onInk.copy(alpha = 0.1f)),
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.footer_copyright),
                style = MaterialTheme.typography.bodySmall,
                color = orvaleColors.onInk.copy(alpha = 0.45f),
            )
            Text(
                text = stringResource(R.string.footer_attribution),
                style = MaterialTheme.typography.bodySmall,
                color = orvaleColors.onInk.copy(alpha = 0.45f),
                modifier = Modifier.padding(top = 4.dp),
            )
        }
    }
}

@Composable
private fun FooterLink(
    label: String,
    onClick: () -> Unit,
) {
    val orvaleColors = LocalOrvaleColors.current
    Row(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(6.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = orvaleColors.onInk.copy(alpha = 0.8f),
        )
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            tint = orvaleColors.onInk.copy(alpha = 0.45f),
            modifier = Modifier.size(14.dp),
        )
    }
}
