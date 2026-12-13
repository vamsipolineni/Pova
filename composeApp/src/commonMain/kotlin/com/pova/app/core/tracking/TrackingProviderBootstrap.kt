package com.pova.app.core.tracking

import com.pova.app.features.simkl.SimklAuthRepository
import com.pova.app.features.simkl.SimklMutationRepository
import com.pova.app.features.simkl.SimklLibraryRepository
import com.pova.app.features.simkl.SimklProgressRepository
import com.pova.app.features.simkl.SimklRatings
import com.pova.app.features.simkl.SimklTrackingLibraryProvider
import com.pova.app.features.simkl.SimklTrackingProgressProvider
import com.pova.app.features.simkl.SimklWatchedSyncAdapter
import com.pova.app.features.simkl.SimklSyncRepository
import com.pova.app.features.tracking.TrackingProviderRegistry
import com.pova.app.features.mdblist.MdbListTracker
import com.pova.app.features.trakt.TraktAuthRepository
import com.pova.app.features.trakt.TraktScrobbleRepository
import com.pova.app.features.trakt.TraktTrackingLibraryProvider
import com.pova.app.features.trakt.TraktTrackingProgressProvider
import com.pova.app.features.watching.sync.TraktWatchedSyncAdapter

fun ensureTrackingProvidersRegistered() {
    MdbListTracker.register()
    TraktAuthRepository.descriptor
    TraktScrobbleRepository.ensureRegistered()
    SimklAuthRepository.descriptor
    SimklSyncRepository.state
    SimklLibraryRepository.uiState
    SimklProgressRepository.uiState
    SimklMutationRepository.ensureRegistered()
    TrackingProviderRegistry.registerLibraryProvider(TraktTrackingLibraryProvider)
    TrackingProviderRegistry.registerLibraryProvider(SimklTrackingLibraryProvider)
    TrackingProviderRegistry.registerWatchedProvider(TraktWatchedSyncAdapter)
    TrackingProviderRegistry.registerWatchedProvider(SimklWatchedSyncAdapter)
    TrackingProviderRegistry.registerProgressProvider(TraktTrackingProgressProvider)
    TrackingProviderRegistry.registerProgressProvider(SimklTrackingProgressProvider)
    TrackingProviderRegistry.registerRatingProvider(SimklRatings)
}
