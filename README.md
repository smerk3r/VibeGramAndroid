# VibeGram Android

An independent Android messenger prototype. This project is not affiliated with Telegram.

## Current prototype

- Jetpack Compose interface with Chats, Profile and Settings tabs.
- Demo chat screens, including a placeholder `@VibeGram` bot conversation.
- First-launch starter balance: 1,000 Stars and 10 Gram, stored locally on the device.
- GitHub Actions workflow builds a debug APK.

## Build the APK

Open the repository's **Actions** tab and run **Android APK**, or push a commit to `main`.

When the workflow finishes, open its run and download the `VibeGram-debug-apk` artifact.

## Important status

This is an early UI prototype. Chats are local demo data; there is no production server, real multi-device account system, message delivery, verification-code service, push notifications, or owner broadcast system yet. The displayed starter balance is a local prototype balance, not a transferable or server-verified currency.

## Project

- Android: Kotlin + Jetpack Compose
- Minimum Android version: Android 7.0 (API 24)
- Package: `com.vibegram.android`
