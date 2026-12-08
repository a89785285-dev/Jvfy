# BLOCK MASTER

Native Android migration workspace for the original BLOCK MASTER puzzle game.

## Non-negotiable rule

**NO CHANGES — NATIVE PORT ONLY.** Preserve the original appearance, gameplay rules, scoring, features, content, interactions, and behavior. Do not redesign, remove, add, rebalance, or reinterpret anything. Any unavoidable platform difference must be documented and approved before implementation.

## Branches

- `main`: original repository baseline.
- `native-port`: isolated native migration work.

## Current progress

- Audited the original archive `BLOCK-MASTER-all-phones-optimized.zip`.
- Added a Kotlin board core that ports the 8×8 board mechanics from the original `js/board.js`.
- Added unit tests for placement, line detection/clearing, and fit detection.
- Added a Gradle Kotlin/JVM test harness for the platform-independent core.
- The source archive itself remains the immutable reference input and has not been replaced.

## Important unresolved source conflict

The handoff document states fixed scoring, but the actual `js/scoring.js` contains score thresholds and multipliers. The native scoring port is intentionally blocked until the intended canonical behavior is confirmed. See [docs/SOURCE_AUDIT.md](docs/SOURCE_AUDIT.md).

## Project layout

```text
core/
  src/main/kotlin/com/blockmaster/core/   # Platform-independent game rules
  src/test/kotlin/com/blockmaster/core/   # Rule tests
docs/
  SOURCE_AUDIT.md
  ARCHITECTURE.md
  MIGRATION.md
```

## Build status

The core build files are in place, but this environment did not have Gradle installed, so tests have not yet been executed. No Android APK has been produced by this native branch.

## License

The project is licensed under the Apache License, Version 2.0. See [LICENSE](LICENSE).

SPDX-License-Identifier: Apache-2.0

The project owner states that BLOCK MASTER was built from scratch. The origin and redistribution rights of every included icon, image, font, audio file, and other third-party asset must still be checked separately before an F-Droid submission.
