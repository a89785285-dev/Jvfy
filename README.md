# BLOCK MASTER

Native Android migration workspace for the original BLOCK MASTER puzzle game.

## Non-negotiable rule

**NO CHANGES — NATIVE PORT ONLY.** Preserve the original appearance, gameplay rules, scoring, features, content, interactions, and behavior. Do not redesign, remove, add, rebalance, or reinterpret anything. Any unavoidable platform difference must be documented and approved before implementation.

## Branches

- `main`: original repository baseline.
- `native-port`: isolated native migration work.

## Current progress

- Audited the original archive `BLOCK-MASTER-all-phones-optimized.zip`.
- Added Kotlin board, scoring, piece-deal, game-session, and level-goal models.
- Added unit tests for placement, line detection/clearing, scoring thresholds, level progression, and undo behavior.
- Added a Gradle Kotlin/JVM test harness and the Gradle 8.9 Wrapper.
- Added regression fixes for undo restoration, stage-goal tracking, world unlocking, and piece-deal fallback.
- The source archive itself remains the immutable reference input and has not been replaced.

## Remaining source-parity work

The handoff notes and executable JavaScript differ on scoring and the available piece pool. The native implementation follows the executable source for the currently ported scoring and piece definitions, but full gameplay parity still requires broader comparison and device testing. See [docs/SOURCE_AUDIT.md](docs/SOURCE_AUDIT.md).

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

Use `./gradlew :core:test` to run the core regression tests and `./gradlew :app:assembleDebug` to build a debug APK. CI results are required before treating the branch as verified.
