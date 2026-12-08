# Native migration architecture

## Modules
- `core/`: platform-independent game data and rules.
- `app/`: Android lifecycle, native input, rendering, audio, vibration, and persistence adapters.
- `reference/original-web/`: immutable source snapshot for parity checks.
- `tests/`: rule tests and behavior-parity tests.

## First implementation slice
The current native core includes:
- 8×8 grid, piece occupancy, placement validation, and line removal
- scoring thresholds, line-clear rewards, and Perfect bonus
- weighted piece generation and fair-deal fallback
- game-session state, undo, shuffle, and coin accounting
- level goals and sequential progression model

Remaining parity work includes checking every scoring/reward path against the JavaScript source, verifying persistence compatibility, comparing animation/input timing, and testing the renderer on real devices.

## Rendering strategy
Use a custom Android `View`/Canvas renderer rather than embedding a WebView. The renderer must reproduce the measured original layout, colors, cell geometry, piece tray, and animations. It must not introduce a new visual design.

## Input strategy
Use Android pointer/touch events. Drag geometry and drop-target rounding must be compared against the original `js/drag-drop.js` and `js/board.js` before claiming parity.

## Persistence strategy
Map the existing `blockmaster.` keys and saved-game shape only after inspecting every read/write path. Do not silently reset or reinterpret existing player data.
