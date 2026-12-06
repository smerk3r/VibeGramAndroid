# VibeGram source languages

VibeGram uses the requested language/tooling set:

- **Kotlin** — Android UI and app behavior (Jetpack Compose).
- **Java** — Android/JNI bridge.
- **C++** — native core entry point.
- **C** — small native core function called by C++.
- **CMake** — configures and builds the native library.
- **Shell** — repository source check used in CI.
- **Other** — Android XML resources/manifest, Gradle Kotlin DSL, GitHub Actions YAML and Markdown documentation.

This is an implementation choice, not a promise to reproduce Telegram's language percentages. VibeGram is an independent project and does not copy Telegram source code.
