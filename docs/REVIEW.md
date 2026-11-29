# Project review — 2026-11-29

Reviewed branch: `native-port`
Base branch: `main`

## Findings

### 1. Android application module is missing — blocking
The current settings file includes only `:core`. There is no `:app` module, Android Gradle Plugin, Android manifest, Activity, resources, or Android entry point. This branch is currently a Kotlin/JVM core prototype, not an Android Native app and cannot produce an APK.

### 2. Original game source is not in this repository — blocking
The `main` branch contains only the project README. The `native-port` branch adds Kotlin core and documentation, but does not include the original HTML/CSS/JavaScript source, original assets, or the handoff file. This means source-to-native parity cannot be fully audited from this repository alone. Do not treat the repository as a complete source backup.

### 3. JUnit Platform dependency mismatch — fixed in this review
The core test task used `useJUnitPlatform()` while depending only on the generic `kotlin("test")` artifact. The dependency is now explicit for JUnit 5, with the Jupiter engine and platform launcher configured.

### 4. Tests have not been run — unresolved
There is no Gradle wrapper (`gradlew`, wrapper JAR, or wrapper properties) in the repository, and no build/test result is recorded. The dependency correction is not proof that the tests pass. A reproducible wrapper and CI build should be added before treating this core as validated.

### 5. Core implementation is only a partial rule slice
The Kotlin code currently covers board placement and line clearing. It does not yet implement the full game state, scoring, weighted piece generation, combo/perfect behavior, undo/shuffle, persistence compatibility, audio, animation, touch/drag behavior, or UI. This is documented as an intentional incomplete slice, not a complete port.

### 6. Source behavior conflicts remain unresolved
The earlier source audit found discrepancies between the handoff description and executable JavaScript regarding scoring and the piece pool. Native scoring and piece generation must remain unimplemented until the intended original behavior is confirmed. Do not silently choose one version.

## Recommended order

1. Import the exact original web source, assets, and handoff into a read-only `reference/original-web/` directory.
2. Add a Gradle wrapper and CI workflow; run the Kotlin core tests.
3. Confirm the canonical scoring and piece pool against the actual game version the owner wants preserved.
4. Add the Android application module and migrate one subsystem at a time.
5. Compare deterministic gameplay, saved-game data, visuals, touch behavior, audio, and performance against the original before producing a release APK.

## Safety of changes made during review

Only `core/build.gradle.kts` was changed in this review, to make its JUnit 5 test runtime explicit. No game rules, visuals, or original source files were changed.
