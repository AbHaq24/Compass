# Project Architecture

## Intended End-to-End Pipeline

```text
Microphone
  → Offline Speech-to-Text
  → Qwen2.5-0.5B-Instruct
  → Structured intent and parameter extraction
  → Kotlin validation
  → Android scheduling APIs
  → Confirmation
```

## Component Breakdown

| Stage | Status | Notes |
| --- | --- | --- |
| Microphone capture | **Completed (Dev Test)** | Currently uses `MediaRecorder` to save `.m4a` files for hardware/permission verification. Final app will process audio temporarily and discard it after transcription. |
| Offline Speech-to-Text | **Planned** | Will transcribe temporary audio buffer/file on-device without network access. |
| Qwen2.5-0.5B-Instruct | **Planned** | Preferred Small Language Model for local intent and parameter extraction. |
| Structured Intent & Parameter Extraction | **Planned** | Target domains: alarms, notes, reminders, calendar events. |
| Kotlin Validation | **Planned** | Validate extracted fields, types, and ranges before invoking Android APIs. |
| Android Scheduling APIs | **Planned** | Native Android intents/APIs for alarms, reminders, notes, and calendar events. |
| Confirmation | **Planned** | Display/speak confirmation of the scheduled action to the user. |

## Privacy & Audio Handling Requirement

- **Final Behavior:** User audio must **never** be permanently saved. Audio must be discarded immediately after transcription.
- **Current Behavior (Dev Baseline Only):** `MainActivity.kt` saves `.m4a` recordings to `getExternalFilesDir(Environment.DIRECTORY_MUSIC)` solely to verify microphone access and audio quality during early development.

## Unverified Assumptions

- On-device inference latency, RAM footprint, and thermal impact of `Qwen2.5-0.5B-Instruct` + offline STT on target Android devices have not yet been benchmarked.
- Quantization format and runtime engine for `Qwen2.5-0.5B-Instruct` are not yet finalized.
