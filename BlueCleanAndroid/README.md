# BlueClean Android

Modern dark-blue Android storage assistant starter project.

## Build an installable APK
1. Install Android Studio (current stable) and Android SDK Platform 35.
2. Open this folder in Android Studio.
3. Allow Gradle sync to finish.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Find the APK at `app/build/outputs/apk/debug/app-debug.apk`.

## What it does
- Shows used, total, and available internal storage.
- Refreshes storage information on demand.
- Opens Android's built-in storage settings for app-cache management.

## Android limitation
Android does not permit normal third-party apps to silently clear other apps' private cache directories. BlueClean therefore sends the user to system settings rather than claiming to clean caches it cannot access.


## Build APK on GitHub (no local Android Studio required)
1. Create a new **public or private** GitHub repository.
2. Upload all files and folders from this project to the repository (including `.github/workflows/build-apk.yml`).
3. Open the repository's **Actions** tab.
4. Select **Build BlueClean APK** and choose **Run workflow**, or push a commit to `main`.
5. When the workflow succeeds, open its run and download the **BlueClean-debug-apk** artifact.

The workflow builds a debug APK using Java 17, Android SDK 35, and Gradle 8.9.
