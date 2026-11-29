# Migration log

## 2026-11-29 — Initial native core slice
- Created the isolated `native-port` branch.
- Added a pure Kotlin board model corresponding to the deterministic rules in the original `js/board.js`.
- Added unit tests for board dimensions, placement bounds, row clearing, row/column intersection deduplication, and fit detection.
- Did not change the original game source or choose a scoring interpretation.
- Not yet built or executed in an Android app. The Kotlin tests are authored but require a Kotlin/JVM Gradle test harness before they can be run.
