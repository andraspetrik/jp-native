# jp-native

Offline-first note-taking app for desktop (macOS, Windows, Linux), Android and iOS, built with Kotlin Multiplatform and Compose Multiplatform.

> **Status:** early skeleton. The app only shows a greeting for now.

## Roadmap

1. Basic notes: notebooks, trash, search, autosave
2. Markdown preview, `.md` import and export
3. Joplin-compatible synchronization

## Modules

| Module | Purpose |
|---|---|
| `core` | Platform-independent logic |
| `ui` | Shared Compose UI |
| `desktopApp`, `androidApp`, `iosApp` | Thin platform launchers |

## Building

Requires JDK 21. Android builds also need the Android SDK, iOS builds need macOS and Xcode.

```bash
./gradlew :desktopApp:run            # run the desktop app
./gradlew :androidApp:installDebug   # install on a connected device or emulator
./gradlew :core:jvmTest              # run the tests on the JVM
open iosApp/iosApp.xcodeproj         # then run from Xcode
```

## License

[AGPL-3.0-or-later](LICENSE)
