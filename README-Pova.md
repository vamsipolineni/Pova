# Pova for Android

Pova is a phone-first fork of NuvioMobile 1.0.1. It uses the upstream catalog, provider, and playback code and includes shortcuts for Streaming Catalogs and Yoru’s Repo. The Android package ID is `com.pova.app`. Android installs this build separately from earlier Screenroom and Pova test builds, with its own app data.

## Set up the app

1. In Settings, open Add-ons. Tap **Use Streaming Catalogs**, then install the add-on.
2. Open Plugins. Tap **Use Yoru’s Repo**, then install the repository and select the providers you want to use.
3. Open a catalog, choose a title, and select a source. The catalog supplies browsing rows. Playback depends on the selected provider.

## Build from source

Use JDK 17 with the Android SDK platform 37.1 and set `ANDROID_HOME` to the SDK directory. Create an empty `local.properties` in the project root if Android Studio has yet to create one. Run this from the project root on Windows:

```powershell
.\gradlew.bat :androidApp:assembleFullDebug -Pnuvio.android.distribution=full -Pnuvio.ios.distribution=appstore
```

On macOS or Linux, use `./gradlew` in place of `.\gradlew.bat`. The APK is written to `androidApp/build/outputs/apk/full/debug/`.

## Android updates

Pova checks [Pova Releases](https://github.com/vamsipolineni/Pova/releases) when the app opens. Users can also check from Settings → About. If a newer release has a compatible APK, Pova offers to download it and opens Android’s installer for confirmation.

To ship an update, increase both fields in `iosApp/Configuration/Version.xcconfig`, build the full Android APK, and publish a GitHub Release with a matching semantic version tag. For a single ARM64 APK, run `:androidApp:assembleFullRelease -Ppova.release.abi=arm64-v8a -Pnuvio.android.distribution=full -Pnuvio.ios.distribution=appstore`. Attach a universal APK such as `Pova-Android.apk`, or APKs named with their Android ABIs. Sign updates with the same key as the APK users already installed. Use a dedicated release signing key for production and keep it outside the repository.

The upstream source is [NuvioMobile 1.0.1](https://github.com/NuvioMedia/NuvioMobile/tree/1.0.1) at commit `3cfc311b494f25213f5b95a3afdfa619b83ceb50`. See `LICENSE` for GPL-3.0 terms.
