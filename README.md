# VibeGram Android

An independent Android messenger prototype. This project is not affiliated with Telegram.

## Version 0.3.0

- Jetpack Compose interface with Chats, Profile and Settings tabs.
- Every installation creates a persistent internal VibeGram ID in the format `VG-XXXXXXXX`.
- Editable display name and username.
- The internal ID, profile fields, starter balance, selected tab and local demo chat history are stored on the device.
- First-launch starter balance: 1,000 Stars and 10 Gram.
- GitHub Actions workflow builds a debug APK.

## Build the APK

Open the repository's **Actions** tab. Select **Build one VibeGram APK** and download the `VibeGram-latest` artifact after a successful run. Pushes to `main` also start the workflow.

## Important status

This is still a local Android prototype, not a production multi-user messenger. The `VG-XXXXXXXX` value is an internal VibeGram account identifier, not a real phone number and cannot receive calls or SMS. Accounts are currently stored only on the current device. There is no shared backend, remote registration/login, cross-device synchronization, real message delivery, verification-code service, push notifications, or owner broadcast server yet. Do not use the demo profile as a real account or treat the displayed balance as transferable currency.

A server and secure authentication system are required before users can sign in on multiple devices or exchange messages over the internet. Verification secrets must never be exposed in an admin panel.

## Project

- Android: Kotlin + Jetpack Compose
- Minimum Android version: Android 7.0 (API 24)
- Package: `com.vibegram.android`
