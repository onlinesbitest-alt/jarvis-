# JARVIS Android starter — GitHub-ready project

This repository is a **buildable starter project**, not a finished Iron Man-style assistant. It contains an Android app shell, speech-to-text launch, Android text-to-speech, document picker, a foreground-service scaffold, and VoiceInteractionService declarations.

## Build on GitHub

1. Create a new GitHub repository.
2. Extract this ZIP on your device/computer.
3. Upload the **contents** of this folder to the repository root. `settings.gradle.kts`, `build.gradle.kts`, and `app/` must be visible at the top level. Do not upload this ZIP as a nested file.
4. Commit to the `main` branch.
5. Open **Actions → Build JARVIS APK → Run workflow** (or let the push trigger it).
6. When the run succeeds, download the `JARVIS-debug-APK` artifact.

The workflow checks required files and Java/Kotlin 17 settings, installs Android SDK 35, runs `:app:assembleDebug`, checks the APK and uploads it. It retries temporary dependency download failures. Retries cannot fix invalid source code, incompatible dependencies, missing credentials, or persistent repository outages.

## What is and is not implemented

Implemented in this starter:
- Basic dark JARVIS screen and command field.
- Android speech-recognition intent and text-to-speech response.
- Android document picker.
- Foreground microphone-service notification scaffold.
- VoiceInteractionService and session-service declarations.
- GitHub Actions APK build workflow.

Not implemented yet:
- Gemini API/backend integration.
- Actual wake-word detection. The microphone service currently displays a notification only; it does not listen for or detect “Jarvis”.
- Reliable always-on / screen-off hotword operation. Android background microphone restrictions and device-specific behavior must be addressed and tested.
- Full default-assistant session UX and device verification.
- Full file manager/editor, WhatsApp/SMS/calling automation, media recording suite, or voice cloning.

Do not advertise these unfinished items as working features. Gemini needs a secure backend and a configured API credential; do not commit a private API key to this repository.

## Compatibility

- Android Gradle Plugin 8.7.3
- Kotlin Android plugin 2.0.21
- Gradle 8.9 (provided by the workflow)
- Java 17
- compileSdk 35 / targetSdk 35 / minSdk 26

## Build status

This environment does not have Gradle or an Android SDK installed and cannot access the internet to download them. Therefore, I have not been able to compile or device-test an APK here. The GitHub Actions workflow is supplied to perform the real build in GitHub; its success must be confirmed by an actual green run.
