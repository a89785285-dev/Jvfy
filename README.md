# Block Master

Block Master is a native Android puzzle game written in Kotlin.

## Maintainer requirements

The game must remain unchanged unless the maintainer explicitly requests a specific change. Preserve the existing visual design, gameplay, scoring, sounds, interactions, and assets. Repository preparation must not silently redesign or rebalance the game.

## Android source and current test status

The Android project has so far been supplied as a ZIP archive containing the BlockMaster Gradle project. It is not yet published as a directly browsable Android source tree in this repository.

The maintainer approved com.blockmaster.game as the application ID. A locally prepared candidate was changed only in the app Gradle configuration and the two Kotlin package declarations. The maintainer reports that the resulting APK installed as an update over the previously installed app and that the game, visuals, sounds, and gameplay worked correctly.

Important: that tested candidate archive has not yet been synchronized into this branch. Do not treat the current main archive or the differently named archive in PR #10 as the verified candidate. The build workflow expects the exact input filename BlockMaster-Android.zip.

## F-Droid preparation

The repository is not yet ready for official F-Droid submission. The current blockers and verified facts are tracked in F-DROID_READINESS.md.

- Ownership and project-origin record: OWNERSHIP.md
- Asset provenance audit: ASSET_PROVENANCE.md
- F-Droid readiness audit: F-DROID_READINESS.md

The maintainer's statements about authorship are recorded as statements, not independent legal verification. Review the provenance and redistribution rights of all source files and artwork before release.

## License

The repository includes the Apache License 2.0. It applies only to material for which the project has the necessary rights to grant that license; it does not automatically relicense third-party material.
