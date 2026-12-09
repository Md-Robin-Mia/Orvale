package com.example.ui

import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.R
import com.example.data.OrvaleCatalog
import com.example.ui.components.OrvaleBrandLogo
import com.example.ui.navigation.DownloadRoute
import com.example.ui.navigation.HomeRoute
import com.example.ui.navigation.ProductDetailRoute
import com.example.ui.navigation.ProductsRoute
import com.example.ui.screens.DownloadScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProductDetailScreen
import com.example.ui.screens.ProductsScreen
import com.example.ui.theme.LocalOrvaleColors
import com.example.ui.theme.OrvaleTheme
import kotlinx.coroutines.launch

private data class TopLevelNavItem<T : Any>(
    val route: T,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrvaleApp(
    widthSizeClass: WindowWidthSizeClass,
    viewModel: OrvaleViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val systemDark = isSystemInDarkTheme()
    val isDark = uiState.isDarkOverride ?: systemDark
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !isDark
            controller.isAppearanceLightNavigationBars = !isDark
        }
    }

    OrvaleTheme(darkTheme = isDark) {
        val orvaleColors = LocalOrvaleColors.current
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = backStackEntry?.destination
        val snackbarHostState = remember { SnackbarHostState() }
        val coroutineScope = rememberCoroutineScope()
        val context = LocalContext.current

        val topLevelItems = remember {
            listOf(
                TopLevelNavItem(
                    route = HomeRoute,
                    labelRes = R.string.nav_home,
                    selectedIcon = Icons.Rounded.Home,
                    unselectedIcon = Icons.Outlined.Home,
                    testTag = "nav_home_tab",
                ),
                TopLevelNavItem(
                    route = ProductsRoute,
                    labelRes = R.string.nav_products,
                    selectedIcon = Icons.Rounded.Apps,
                    unselectedIcon = Icons.Outlined.Apps,
                    testTag = "nav_products_tab",
                ),
                TopLevelNavItem(
                    route = DownloadRoute,
                    labelRes = R.string.nav_download,
                    selectedIcon = Icons.Rounded.Download,
                    unselectedIcon = Icons.Outlined.Download,
                    testTag = "nav_download_tab",
                ),
            )
        }

        fun navigateTopLevel(route: Any) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        val useNavigationRail = widthSizeClass != WindowWidthSizeClass.Compact

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                androidx.compose.foundation.layout.Column {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.94f),
                        ),
                        title = {
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable { navigateTopLevel(HomeRoute) }
                                    .padding(vertical = 4.dp, horizontal = 2.dp),
                                contentAlignment = Alignment.CenterStart,
                            ) {
                                OrvaleBrandLogo()
                            }
                        },
                        actions = {
                            Surface(
                                modifier = Modifier
                                    .padding(end = 12.dp)
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { viewModel.toggleTheme(isDark) }
                                    .testTag("theme_toggle_button"),
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, orvaleColors.border),
                            ) {
                                Box(
                                    modifier = Modifier.size(40.dp),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = if (isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                        contentDescription = stringResource(
                                            if (isDark) R.string.cd_switch_to_light else R.string.cd_switch_to_dark,
                                        ),
                                        tint = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                        },
                    )
                    HorizontalDivider(color = orvaleColors.border.copy(alpha = 0.8f))
                }
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 0.dp,
                    ) {
                        topLevelItems.forEach { item ->
                            val selected = when (item.route) {
                                HomeRoute -> currentDestination?.hasRoute<HomeRoute>() == true
                                ProductsRoute -> currentDestination?.hasRoute<ProductsRoute>() == true ||
                                    currentDestination?.hasRoute<ProductDetailRoute>() == true
                                DownloadRoute -> currentDestination?.hasRoute<DownloadRoute>() == true
                                else -> false
                            }
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(item.route) },
                                modifier = Modifier.testTag(item.testTag),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = stringResource(item.labelRes),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(item.labelRes),
                                        style = MaterialTheme.typography.labelSmall,
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = orvaleColors.onAccent,
                                    selectedTextColor = MaterialTheme.colorScheme.onSurface,
                                    indicatorColor = orvaleColors.accent,
                                    unselectedIconColor = orvaleColors.mutedForeground,
                                    unselectedTextColor = orvaleColors.mutedForeground,
                                ),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight(),
                    ) {
                        topLevelItems.forEach { item ->
                            val selected = when (item.route) {
                                HomeRoute -> currentDestination?.hasRoute<HomeRoute>() == true
                                ProductsRoute -> currentDestination?.hasRoute<ProductsRoute>() == true ||
                                    currentDestination?.hasRoute<ProductDetailRoute>() == true
                                DownloadRoute -> currentDestination?.hasRoute<DownloadRoute>() == true
                                else -> false
                            }
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(item.route) },
                                modifier = Modifier.testTag(item.testTag),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = stringResource(item.labelRes),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(item.labelRes),
                                        style = MaterialTheme.typography.labelSmall,
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = orvaleColors.onAccent,
                                    selectedTextColor = MaterialTheme.colorScheme.onSurface,
                                    indicatorColor = orvaleColors.accent,
                                    unselectedIconColor = orvaleColors.mutedForeground,
                                    unselectedTextColor = orvaleColors.mutedForeground,
                                ),
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .background(orvaleColors.border)
                            .padding(end = 1.dp),
                    )
                }

                NavHost(
                    navController = navController,
                    startDestination = HomeRoute,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                ) {
                    composable<HomeRoute> {
                        HomeScreen(
                            products = uiState.products,
                            featuredVersion = uiState.featuredVersionLabel,
                            widthSizeClass = widthSizeClass,
                            onExploreProducts = { navigateTopLevel(ProductsRoute) },
                            onOpenDownload = { navigateTopLevel(DownloadRoute) },
                            onOpenProductDetail = { slug ->
                                navController.navigate(ProductDetailRoute(slug))
                            },
                            onNavigateHome = { navigateTopLevel(HomeRoute) },
                        )
                    }

                    composable<ProductsRoute> {
                        ProductsScreen(
                            products = uiState.products,
                            widthSizeClass = widthSizeClass,
                            onOpenProductDetail = { slug ->
                                navController.navigate(ProductDetailRoute(slug))
                            },
                            onNavigateHome = { navigateTopLevel(HomeRoute) },
                            onNavigateProducts = { navigateTopLevel(ProductsRoute) },
                            onNavigateDownload = { navigateTopLevel(DownloadRoute) },
                        )
                    }

                    composable<ProductDetailRoute> { entry ->
                        val detailRoute: ProductDetailRoute = entry.toRoute()
                        val product = OrvaleCatalog.getProductBySlug(detailRoute.slug)
                        ProductDetailScreen(
                            product = product,
                            widthSizeClass = widthSizeClass,
                            onBackToProducts = {
                                if (!navController.popBackStack()) {
                                    navigateTopLevel(ProductsRoute)
                                }
                            },
                            onOpenDownload = { navigateTopLevel(DownloadRoute) },
                            onNavigateHome = { navigateTopLevel(HomeRoute) },
                            onNavigateProducts = { navigateTopLevel(ProductsRoute) },
                        )
                    }

                    composable<DownloadRoute> {
                        DownloadScreen(
                            releases = uiState.releases,
                            copiedReleaseId = uiState.copiedReleaseId,
                            verificationState = uiState.verificationState,
                            activeDialogRelease = uiState.activeDownloadDialogRelease,
                            widthSizeClass = widthSizeClass,
                            onCopyChecksum = { releaseId ->
                                viewModel.markChecksumCopied(releaseId)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar(
                                        context.getString(R.string.checksum_copied),
                                    )
                                }
                            },
                            onShowDownloadDialog = viewModel::showDownloadDialog,
                            onDismissDownloadDialog = viewModel::dismissDownloadDialog,
                            onVerifyLocalApk = viewModel::verifyLocalApk,
                            onClearVerification = viewModel::clearVerification,
                            onNavigateHome = { navigateTopLevel(HomeRoute) },
                            onNavigateProducts = { navigateTopLevel(ProductsRoute) },
                            onNavigateDownload = { navigateTopLevel(DownloadRoute) },
                        )
                    }
                }
            }
        }
    }
}
