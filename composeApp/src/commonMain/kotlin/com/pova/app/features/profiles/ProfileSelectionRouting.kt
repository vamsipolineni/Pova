package com.pova.app.features.profiles

import com.pova.app.core.ui.PovaToastController
import pova.composeapp.generated.resources.Res
import pova.composeapp.generated.resources.profile_already_active
import org.jetbrains.compose.resources.getString

internal fun routeProfileSelection(
    profile: PovaProfile,
    isEditMode: Boolean,
    activeProfileIndex: Int? = null,
    onEditProfile: (PovaProfile) -> Unit,
    onActiveProfileSelected: (PovaProfile) -> Unit,
    onPinRequired: (PovaProfile) -> Unit,
    onProfileSelected: (PovaProfile) -> Unit,
) {
    when {
        isEditMode -> onEditProfile(profile)
        profile.profileIndex == activeProfileIndex -> onActiveProfileSelected(profile)
        profile.pinEnabled -> onPinRequired(profile)
        else -> onProfileSelected(profile)
    }
}

internal suspend fun showAlreadyActiveProfileToast(profile: PovaProfile) {
    PovaToastController.show(getString(Res.string.profile_already_active, profile.name))
}
