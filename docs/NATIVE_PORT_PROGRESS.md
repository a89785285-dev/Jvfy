# Native port progress — 2026-11-30

## Source baseline
The supplied `BLOCK-MASTER-all-phones-optimized.zip` was inspected directly. The canonical executable game sources are under `bm_final_work/BLOCK-MASTER/js/`, with presentation in `css/` and project decisions in `handoff.md`.

Classic parity is based on the executable source, not older handoff entries:
- 8×8 board and three pieces per deal.
- Weighted piece pool, including the 5-cell straight and 3×3 square still present in `js/pieces.js`.
- Score multiplier thresholds: 500, 1500, 3000, 5000, 8000 (×2 through ×6).
- Placement scoring, line-clear scoring, combo and Perfect bonus as implemented in `js/scoring.js`.
- One free Undo and Shuffle per round; then costs 20 and 30 coins.
- One coin per cleared row/column; end-of-round coins equal floor(score / 5).
- Best score and board behavior as implemented in `js/game.js`.

## Ported to Kotlin core
- `Scoring.kt`: score multiplier and reward formulas.
- `PieceFactory.kt`: weighted shape pool and fair three-piece deals.
- `GameSession.kt`: Classic board flow, placement, line clearing, combo, Perfect, coins, Undo, Shuffle and end-round reward.
- `LevelSystem.kt`: worlds, 100 stages per world, sequential unlocks, stars, stage goal descriptors.
- `NativeParityTest.kt`: scoring thresholds, clear scoring, board clearing, level progression and fair-deal tests.

## CI verification
- GitHub Actions run: https://github.com/a89785285-dev/Jvfy/actions/runs/46315943984
- Core tests: passed.
- Android debug APK build: passed.
- Artifact: `block-master-native-preview-debug`.

## Not complete yet
The Android Activity is still the prior smoke-test screen. The new Kotlin core is compiled and tested but is not yet wired to a playable native Canvas/View interface. The LevelSystem currently models progression and goal descriptions; actual per-stage puzzle boards, fixed piece sequences, goal tracking, and win/fail flow still need implementation. Do not distribute the current debug APK as the finished game.

## Next implementation steps
1. Build the Android-native home, Classic, world map, stage path, and gameplay screens.
2. Connect Canvas/View input to GameSession; add smooth native drag animation.
3. Add deterministic puzzle definitions for all stages, goal counters, completion and progression persistence.
4. Persist Classic state, coins, best score, level unlocks and stars using Android storage.
5. Compare the Android implementation against the original JavaScript behavior, then test on real Android devices.


## Native UI implementation update
- Replaced the smoke-test Activity with a custom Android Canvas game surface (no WebView, HTML, CSS or JavaScript runtime).
- Added native home screen with Classic and Level entry points.
- Added playable Classic board with native drawing, piece selection/drag-to-board input, score/best panels, coin display, Undo, Shuffle and explicit Restart control.
- Added Level world selector (10 worlds), 100-stage grid per world, sequential unlock storage, stage gameplay and objective/progress display.
- Android preferences persist coins, best score and world unlock progress.
- CI run for first native UI commit: https://github.com/a89785285-dev/Jvfy/actions/runs/46317529838 (core tests and debug APK build succeeded).

## Remaining validation before calling it release-ready
- Run CI on the final Restart-control commit and download its APK artifact.
- Exercise all touch zones and gameplay flows on physical Android devices; tune layout for device aspect ratios.
- Complete parity review against the original UI and source, especially exact tray geometry, piece placement feedback, reward timing and persistence.
- The current Level content is procedurally goal-driven; handcrafted stage boards and authored per-stage piece sequences remain future content work. This is an alpha implementation, not a signed release.
