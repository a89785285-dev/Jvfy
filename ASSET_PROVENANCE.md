# Asset provenance audit — Block Master

Audit date: 2026-12-08

## Scope

The earlier asset inspection covered the maintainer-supplied archive BlockMaster-Android (8).zip only. It is not a complete audit of older/original game archives, external repository content, or the later BlockMaster-Android (9).zip candidate.

The newer candidate must be re-inventoried before release. Do not assume that the previous inventory proves that the later archive has identical assets.

## Inventory found in the earlier reviewed archive

The earlier archive contained 13 raster image files used as launcher or store artwork, including:

- ic_launcher-playstore.png
- app/src/main/res/drawable-nodpi/ic_launcher_bg.png
- app/src/main/res/drawable-nodpi/ic_launcher_fg.png
- Launcher icon density variants under the mipmap resource folders.

No separate font, audio, or video files were found in that particular ZIP archive.

## In-game sound implementation found in source

The game does contain sound behavior. In the earlier reviewed GameView.kt:

- Android AudioTrack is imported and used to generate short tones programmatically.
- A tone(...) function creates PCM audio data and plays it through AudioTrack.
- Touch/drag handling starts a tone when a tray piece is picked up.
- Additional tone calls appear in game events such as rotations, placement, line clearing, game over, and sound-setting interaction.
- Vibration is also implemented using Android's Vibrator service.

Therefore, sound effects in that candidate were synthesized by the app's code at runtime; they were not supplied as separate MP3/WAV/OGG files in that archive.

## Provenance information supplied by the maintainer

The maintainer states that the original game designs and source artwork were created by the maintainer, and that all materials they consider part of the game, including visual assets and sounds, were designed by the maintainer.

The maintainer also states that some original design images were submitted to Claude AI and that Claude modified those images without the maintainer specifically requesting those modifications.

This is recorded as maintainer-provided information, not independent verification. The earlier reviewed ZIP did not contain the original source images, a Claude conversation/export, or a per-file mapping from original artwork to modified launcher assets.

## Required checks before release

1. Preserve the original, unmodified design images in a dated backup.
2. Preserve the source project and its earlier dated backups, including the sound-generation code.
3. Preserve the Claude conversation or export showing which original images were supplied and which edited outputs were returned, if available.
4. Map each launcher/store image in the final release archive to its original source and any AI-edited version.
5. Review the terms applicable to the AI service and date of use, and check that supplied input images did not contain third-party material that cannot be redistributed.
6. Confirm the final launcher/store artwork and source code may be distributed under the intended project license. If any asset's terms differ from the source-code license, document that separately.
7. Repeat this audit against the exact source archive and tag proposed for release.

## Current conclusion

The earlier inspected archive contained launcher artwork and source code that synthesized in-game tones at runtime through Android AudioTrack. No separate audio files were included in that archive. The maintainer states that the original designs and game materials were created by the maintainer, but this audit is based on that statement and the earlier inspected archive; it is not independent legal verification or a guarantee that every project file is cleared for distribution.
