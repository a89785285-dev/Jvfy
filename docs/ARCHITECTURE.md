# Native migration architecture

## Modules
- `core/`: platform-independent game data and rules.
- `app/`: Android lifecycle, native input, rendering, audio, vibration, and persistence adapters.
- `reference/original-web/`: immutable source snapshot for parity checks.
- `tests/`: rule tests and behavior-parity tests.

## First implementation slice
The first native slice ports only deterministic board mechanics:
- 8×8 grid
- piece occupancy and placement validation
- placement
- simultaneous full-row/full-column detection
- line removal with intersection deduplication
- empty-board detection

Scoring, random-deal weighting, persistence compatibility, animation timing, and the visual renderer remain separate until their source behavior is fully mapped.

## Rendering strategy
Use a custom Android `View`/Canvas renderer rather than embedding a WebView. The renderer must reproduce the measured original layout, colors, cell geometry, piece tray, and animations. It must not introduce a new visual design.

## Input strategy
Use Android pointer/touch events. Drag geometry and drop-target rounding must be compared against the original `js/drag-drop.js` and `js/board.js` before claiming parity.

## Persistence strategy
Map the existing `blockmaster.` keys and saved-game shape only after inspecting every read/write path. Do not silently reset or reinterpret existing player data.
