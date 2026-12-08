# BLOCK MASTER

BLOCK MASTER is a native Android puzzle game project written in Kotlin.

## Project source

The Android project currently exists in the repository as `BlockMaster-Android.zip`. Its extracted project directory is `BlockMaster/` and includes the app module, Kotlin source, Android manifest, Gradle build files, and launcher resources.

The archive was inspected for the F-Droid preparation work. The source has **not** yet been expanded into a directly browsable project tree in this repository. The archive is retained as the current source snapshot.

## Project details found in the archive

- App label: **Block Master**
- Application ID: `com.example.blockmaster` (temporary placeholder; not yet changed)
- Kotlin / Android Gradle project
- Min SDK: 24
- Target SDK: 34
- No external app libraries declared in the app module
- In-game tones are synthesized in code using Android `AudioTrack`; they are not separate audio files.

## Build workflow

The GitHub Actions workflow currently extracts the ZIP and runs `assembleDebug`. It produces a debug APK artifact for testing. This is not a signed release APK and does not establish F-Droid reproducibility or policy compliance.

## F-Droid preparation

See:
- [F-Droid readiness audit](F-DROID_READINESS.md)
- [Asset provenance audit](ASSET_PROVENANCE.md)
- [Maintainer ownership statement](OWNERSHIP.md)

**Current status: not yet ready for official F-Droid submission.** The source layout, unique application ID, verified reproducible build recipe, release testing, and F-Droid metadata remain to be completed.

## License

The project is published under the Apache License, Version 2.0. See [LICENSE](LICENSE).

SPDX-License-Identifier: Apache-2.0

The maintainer states that the game code and included game materials are their own work. This is a maintainer statement, not independent legal verification. Asset-specific provenance and redistribution rights are documented separately.
