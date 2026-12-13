package com.pova.app.core.storage

import com.pova.app.core.build.AppFeaturePolicy
import com.pova.app.core.sync.SyncManager
import com.pova.app.core.sync.ProfileSettingsSync
import com.pova.app.core.tracking.ensureTrackingProvidersRegistered
import com.pova.app.features.addons.AddonRepository
import com.pova.app.features.catalog.CatalogRepository
import com.pova.app.features.collection.CollectionMobileSettingsRepository
import com.pova.app.features.collection.CollectionRepository
import com.pova.app.features.details.MetaDetailsRepository
import com.pova.app.features.details.MetaScreenSettingsRepository
import com.pova.app.features.home.HomeCatalogSettingsRepository
import com.pova.app.features.home.HomeRepository
import com.pova.app.features.library.LibraryRepository
import com.pova.app.features.membership.MemberAccessRepository
import com.pova.app.features.library.LibraryDisplaySettingsRepository
import com.pova.app.features.notifications.EpisodeReleaseNotificationsRepository
import com.pova.app.features.player.PlayerLaunchStore
import com.pova.app.features.player.PlayerSettingsRepository
import com.pova.app.features.p2p.P2pSettingsRepository
import com.pova.app.features.plugins.PluginRepository
import com.pova.app.features.player.SubtitleRepository
import com.pova.app.features.profiles.ProfileRepository
import com.pova.app.features.profiles.MAX_PROFILES
import com.pova.app.features.search.SearchRepository
import com.pova.app.features.servers.ServerRepository
import com.pova.app.features.settings.ThemeSettingsRepository
import com.pova.app.features.streams.StreamContextStore
import com.pova.app.features.streams.StreamBadgeSettingsRepository
import com.pova.app.features.streams.StreamLaunchStore
import com.pova.app.features.streams.StreamsRepository
import com.pova.app.features.tracking.TrackingProviderRegistry
import com.pova.app.features.tracking.TrackingSettingsRepository
import com.pova.app.core.ui.CardDepthStyleRepository
import com.pova.app.core.ui.PosterCardStyleRepository
import com.pova.app.features.watchprogress.ContinueWatchingPreferencesRepository
import com.pova.app.features.watchprogress.ContinueWatchingEnrichmentCache
import com.pova.app.features.watchprogress.WatchProgressRepository
import com.pova.app.features.watchprogress.WatchProgressSourceCoordinator
import com.pova.app.features.watched.WatchedRepository

internal object LocalAccountDataCleaner {
    fun wipe() {
        ensureTrackingProvidersRegistered()
        TrackingProviderRegistry.removeStoredProfiles(1..MAX_PROFILES)
        SyncManager.cancelAccountSync()
        WatchProgressSourceCoordinator.clearLocalState()
        ProfileSettingsSync.clearAccountState()
        ContinueWatchingEnrichmentCache.clearLocalState()
        WatchProgressRepository.clearLocalState()
        WatchedRepository.clearLocalState()
        LibraryRepository.runAccountStorageWipe {
            wipePlatformStorage()
        }

        ProfileRepository.clearInMemory()
        MemberAccessRepository.clearLocalState()
        AddonRepository.clearLocalState()
        ServerRepository.clearLocalState()
        if (AppFeaturePolicy.pluginsEnabled) {
            PluginRepository.clearLocalState()
        }
        HomeRepository.clear()
        HomeCatalogSettingsRepository.clearLocalState()
        MetaScreenSettingsRepository.clearLocalState()
        com.pova.app.features.shuffle.EpisodeShuffleRepository.clearLocalState()
        LibraryRepository.clearLocalState()
        LibraryDisplaySettingsRepository.clearLocalState()
        ContinueWatchingPreferencesRepository.clearLocalState()
        EpisodeReleaseNotificationsRepository.clearLocalState()
        CollectionMobileSettingsRepository.clearLocalState()
        CollectionRepository.clearLocalState()
        ThemeSettingsRepository.clearLocalState()
        PosterCardStyleRepository.clearLocalState()
        CardDepthStyleRepository.clearLocalState()
        TrackingProviderRegistry.clearLocalState()
        TrackingSettingsRepository.clearLocalState()
        PlayerSettingsRepository.clearLocalState()
        StreamBadgeSettingsRepository.clearLocalState()
        P2pSettingsRepository.clearLocalState()
        CatalogRepository.clear()
        StreamsRepository.clear()
        MetaDetailsRepository.clear()
        SearchRepository.reset()
        SubtitleRepository.clear()
        PlayerLaunchStore.clear()
        StreamLaunchStore.clear()
        StreamContextStore.clear()
    }

    internal fun wipePlatformStorage(wipeStorage: () -> Unit = PlatformLocalAccountDataCleaner::wipe) {
        try {
            wipeStorage()
        } finally {
            ContinueWatchingEnrichmentCache.clearLocalState()
        }
    }
}

internal expect object PlatformLocalAccountDataCleaner {
    fun wipe()
}
