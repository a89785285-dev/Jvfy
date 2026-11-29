# Source audit

## Input package
- Archive: `BLOCK-MASTER-all-phones-optimized.zip`
- Original project root: `bm_final_work/BLOCK-MASTER/`
- The archive contains the editable HTML/CSS/JavaScript project and a generated `www/` copy.
- The original files are treated as read-only references during migration.

## Confirmed game structure
- Board size: 8 × 8.
- Three pieces are dealt per tray.
- A piece is defined by occupied cells and a color.
- A legal placement requires every occupied cell to be inside the board and currently empty.
- Complete rows and columns are cleared together. Intersections are counted once for cell removal.
- A fresh deal retries up to 30 times until at least one of its pieces can fit.
- The browser game stores the current game, best score, and coins using the `blockmaster.` LocalStorage prefix.

## Blocking source discrepancy: scoring
The handoff document describes fixed scoring: +1 per placed block, +200 per cleared line, multi-line and combo bonuses, and +300 for Perfect.

The executable source does not match that description:
- `js/scoring.js` defines score thresholds at 500, 1500, 3000, 5000, and 8000 with multipliers 2 through 6.
- Placement, line-clear, and Perfect rewards are scaled by the current score multiplier.
- `js/game.js` passes the current score into these scoring functions and also passes a multiplier to the +1 animation.

## Blocking source discrepancy: piece pool
The handoff's 24 November update says five-block straight pieces and 3×3 pieces were removed. The executable `js/pieces.js` still includes both `['XXXXX']` and `['XXX','XXX','XXX']`. The current code also contains weighted duplicate entries for smaller shapes.

The native port will not silently remove or add shapes. The executable piece list is the behavior currently present in the source archive, while the handoff describes a different intended state. Confirm the canonical version before finalizing piece generation.

## Migration invariants
- Do not redesign the interface or change gameplay.
- Do not add, remove, or rebalance features.
- Keep the original source unchanged.
- Document platform-specific limitations and obtain approval before implementing any behavior change.

## Current native implementation boundary
The Kotlin board core ports deterministic board mechanics only. It deliberately does not yet implement scoring, random piece generation, or save migration because the source discrepancies above affect those systems.
