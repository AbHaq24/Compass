# Team Workflow

## Repository & Branching

- `main`: Stable, buildable baseline. Do not push broken builds directly to `main`.
- Feature branches: Create a branch per task or module (e.g., `feature/offline-stt`, `feature/qwen-intent`, `docs/test-tracker`).

## Before Committing

1. Ensure the project builds cleanly:
   ```powershell
   .\gradlew.bat assembleDebug --no-daemon --no-parallel
   ```
2. Do **not** commit:
   - `local.properties`
   - `.gradle/`, `.kotlin/`, `build/`
   - `*.apk`, `*.aab`
   - `*.m4a` or any temporary audio recordings
   - IDE local files or credentials/secrets
3. Update `docs/DEVELOPMENT_STATUS.md` when completing a milestone.
