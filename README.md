# BLOCK MASTER

Android Native migration workspace for the original BLOCK MASTER puzzle game.

## Non-negotiable project rule

**NO CHANGES — NATIVE PORT ONLY.**

The only intended change is the implementation platform: migrate the existing game to native Android. Preserve the original appearance, gameplay rules, scoring, features, content, interactions, and behavior. Do not redesign, remove, add, rebalance, or reinterpret anything.

If a platform constraint makes an exact behavior impossible, document the difference and obtain approval before implementing it.

## Repository status

The `main` branch currently contains only this README. The original HTML/CSS/JavaScript source archive and the earlier Android starter are not present in this repository yet. No game source has been modified or replaced.

## Planned structure

```text
/
├── app/                    # Native Android application (Kotlin)
├── core/                   # Game rules and platform-independent logic
├── assets/                 # Original visual/audio assets, preserved
├── reference/
│   └── original-web/       # Immutable reference copy of original web source
├── tests/
│   ├── rules/              # Native game-rule tests
│   └── parity/             # Web-vs-native behavior comparisons
└── docs/
    ├── HANDOFF.md
    ├── ARCHITECTURE.md
    ├── MIGRATION.md
    └── TESTING.md
```

## Migration approach

1. Import and inventory the exact original source and handoff notes.
2. Record the original rules, UI dimensions, assets, interaction details, persistence schema, and audio behavior.
3. Port logic to Kotlin without changing behavior.
4. Recreate the existing UI natively and compare it against the original.
5. Validate deterministic gameplay parity and test performance on real Android devices.
6. Build and test a signed Release APK only after parity checks pass.

See [docs/HANDOFF.md](docs/HANDOFF.md), [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md), [docs/MIGRATION.md](docs/MIGRATION.md), and [docs/TESTING.md](docs/TESTING.md).
