package com.pova.app

import androidx.compose.runtime.Composable
import com.pova.app.features.downloads.DownloadItem
import com.pova.app.features.downloads.DownloadsScreen
import com.pova.app.navigation.DownloadShowRoute
import com.pova.app.navigation.DownloadsRoute
import com.pova.app.navigation.PovaNavigator

@Composable
internal fun DownloadsDestination(
    route: DownloadsRoute,
    navController: PovaNavigator,
    useNativeNavigation: Boolean,
    onOpenDownload: (DownloadItem) -> Unit,
) {
    val onBack = rememberGuardedPopBackStack(navController, route)
    DownloadsScreen(
        onBack = onBack,
        onOpenDownload = onOpenDownload,
        onNavigateToShow = if (useNativeNavigation) {
            { showId, title -> navController.navigate(DownloadShowRoute(showId, title)) }
        } else {
            null
        },
    )
}

@Composable
internal fun DownloadShowDestination(
    route: DownloadShowRoute,
    navController: PovaNavigator,
    onOpenDownload: (DownloadItem) -> Unit,
) {
    val onBack = rememberGuardedPopBackStack(navController, route)
    DownloadsScreen(
        onBack = onBack,
        onOpenDownload = onOpenDownload,
        initialShowId = route.showId,
        onBackFromShow = onBack,
    )
}
