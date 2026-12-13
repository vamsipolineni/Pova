package com.pova.app.features.library

internal expect object LibraryClock {
    fun nowEpochMs(): Long
}
