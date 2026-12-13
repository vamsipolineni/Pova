package com.pova.app.features.watchprogress

internal expect object WatchProgressClock {
    fun nowEpochMs(): Long
}
