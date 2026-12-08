# Block Master

Block Master is a native Android puzzle game written in Kotlin.

## Maintainer requirements

The game must remain unchanged unless the maintainer explicitly requests a specific change. Preserve the existing visual design, gameplay, scoring, sounds, interactions, and assets. Repository preparation must not silently redesign or rebalance the game.

## Android source and current status

The latest conversation upload, `BlockMaster-Android (10).zip`, was inspected on 2026-12-08. It contains a Kotlin Android project under `BlockMaster/`, launcher resources, Gradle configuration, and `BlockMaster.html`.

Important: this upload still declares `com.example.blockmaster` as both namespace and application ID. The maintainer previously approved `com.blockmaster.game` and reported testing a candidate using that ID. The latest upload is therefore not the same as that reported tested candidate. Do not publish or tag this upload as a release until the exact approved candidate is synchronized and verified.

The inspected archive has no Gradle Wrapper. Its app module declares no external app libraries. Its manifest declares VIBRATE and does not declare INTERNET or storage permissions. These are static inspection findings, not a successful build or a complete runtime privacy audit.

## F-Droid preparation

The project is not yet ready for official F-Droid submission. See [F-Droid readiness audit](F-DROID_READINESS.md) for the current blockers and verified facts.

- [Asset provenance audit](ASSET_PROVENANCE.md)
- [Maintainer ownership statement](OWNERSHIP.md)

The maintainer's statements about authorship are recorded as statements, not independent legal verification. Review the provenance and redistribution rights of all source files and artwork before release.

## License

The repository includes the Apache License 2.0. It applies only to material for which the project has the necessary rights to grant it; it does not automatically relicense third-party material.
