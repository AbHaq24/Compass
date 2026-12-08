# Compass — Offline Voice Task Assistant

**Compass** is a group M.Tech capstone project building a privacy-preserving, fully offline Android voice assistant for everyday personal task management (alarms, notes, reminders, and calendar events).

## Problem Statement

Most mobile voice assistants require continuous internet connectivity and send user audio to cloud servers, introducing latency, privacy risks, and unavailability in offline environments. Compass aims to run speech-to-text (STT) and structured intent extraction locally on-device on Android without cloud dependencies.

## Project Objectives

- Capture voice commands on-device and transcribe them using an offline STT engine.
- Extract structured intents and parameters (alarms, notes, reminders, calendar events) using a compact on-device Small Language Model (**Qwen2.5-0.5B-Instruct**).
- Validate extracted parameters in Kotlin and invoke native Android scheduling/task APIs.
- Provide clear user confirmation without permanently storing user audio.

> **Important Product Requirement:** The final application must **not** permanently save user audio. Audio must be processed temporarily in memory or short-lived buffers and discarded immediately after transcription. The current `.m4a` file-saving implementation in `MainActivity.kt` is strictly a development test baseline to verify microphone capture.

## Proposed Architecture

```text
Microphone
  → Offline Speech-to-Text (planned)
  → Qwen2.5-0.5B-Instruct (planned)
  → Structured intent and parameter extraction (planned)
  → Kotlin validation (planned)
  → Android scheduling APIs (planned)
  → User confirmation (planned)
```

See [docs/PROJECT_ARCHITECTURE.md](docs/PROJECT_ARCHITECTURE.md) for details on completed vs. planned components.

## Current Implementation Status

- **Completed:**
  - Minimal native Kotlin Android project (`com.capstone.offlineassistant`) using XML layouts and `android.app.Activity`.
  - Gradle Wrapper (`8.11.1`), AGP (`8.9.1`), Kotlin (`2.0.21`), `compileSdk = 36`, `minSdk = 29`, `targetSdk = 36`.
  - Runtime `RECORD_AUDIO` permission handling and local audio recording test using Android's `MediaRecorder` (`MPEG_4` / `AAC`, `.m4a` saved to app-specific external files directory).
  - Verified on a physical Android phone with Wi-Fi and mobile data disabled.
- **Not Yet Implemented:**
  - Offline STT integration, Qwen2.5-0.5B-Instruct integration, intent/parameter extraction, Kotlin validation, Android scheduling APIs, and automatic audio disposal.

See [docs/DEVELOPMENT_STATUS.md](docs/DEVELOPMENT_STATUS.md) for the full breakdown.

## Technology Stack

- **Language:** Kotlin (`2.0.21`)
- **UI:** Native Android XML layouts (`android.app.Activity`, no Jetpack Compose or AndroidX)
- **Build System:** Gradle Wrapper (`8.11.1`), Android Gradle Plugin (`8.9.1`)
- **JDK:** Eclipse Temurin JDK 17
- **Android SDK:** Platform 36, Build Tools 36.0.0 (`minSdk = 29`, `targetSdk = 36`)
- **Planned On-Device AI:** Offline STT + `Qwen2.5-0.5B-Instruct`

## How to Build and Run

1. Ensure JDK 17 is installed and `local.properties` points to your Android SDK (e.g., `sdk.dir=C:\\Android\\Sdk`).
2. Build the debug APK using the Gradle Wrapper (configured for low-RAM systems):
   ```powershell
   .\gradlew.bat assembleDebug --no-daemon --no-parallel
   ```
3. Install on a connected Android device via ADB:
   ```powershell
   adb install -r app\build\outputs\apk\debug\app-debug.apk
   ```

## Team Collaboration

See [docs/TEAM_WORKFLOW.md](docs/TEAM_WORKFLOW.md) for branching, commit, and testing guidelines, and [docs/TESTING_STRATEGY.md](docs/TESTING_STRATEGY.md) for evaluation metrics.
