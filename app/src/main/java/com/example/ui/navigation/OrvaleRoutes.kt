package com.example.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object HomeRoute

@Serializable
data object ProductsRoute

@Serializable
data class ProductDetailRoute(val slug: String)

@Serializable
data object DownloadRoute
