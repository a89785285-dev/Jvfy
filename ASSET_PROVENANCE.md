# Asset provenance audit — BLOCK MASTER

Audit date: 2026-12-08  
Candidate archive reviewed: `BlockMaster-Android (8).zip`

## Scope

This review covers only the files present in the candidate Android archive. It is not a complete audit of any older/original game archive, external repository content, or assets not included in this ZIP.

## Inventory found in the reviewed archive

The archive contains 13 raster image files, all used as launcher artwork or store artwork:

- `ic_launcher-playstore.png`
- `app/src/main/res/drawable-nodpi/ic_launcher_bg.png`
- `app/src/main/res/drawable-nodpi/ic_launcher_fg.png`
- Launcher icon density variants under `app/src/main/res/mipmap-hdpi/`, `mipmap-mdpi/`, `mipmap-xhdpi/`, `mipmap-xxhdpi/`, and `mipmap-xxxhdpi/`

No separate font, audio, or video files were found in this particular ZIP archive.

### In-game sound implementation found in source

The game does contain sound behavior in this archive. In `BlockMaster/app/src/main/java/com/example/blockmaster/GameView.kt`:

- Android `AudioTrack` is imported and used to generate short tones programmatically.
- A `tone(...)` function creates PCM audio data and plays it through `AudioTrack`.
- The touch/drag handling code starts a tone when a tray piece is picked up (`dragI = i; ... tone(520, 50)`).
- Additional tone calls appear in game events such as rotations, placement, line clearing, game over, and sound-setting interaction.
- Vibration is also implemented using Android's `Vibrator` service.

Therefore, the sound effects in this candidate build are synthesized by the app's code at runtime; they are not supplied as separate MP3/WAV/OGG files in this archive. This explains why the ZIP contains sound behavior despite having no separate audio assets.

The Android manifest declares the VIBRATE permission. The app module currently declares no external app libraries.

## Provenance information supplied by the maintainer

The maintainer states that the original game designs and source artwork were created by the maintainer, and that all materials they consider part of the game—including visual assets and sounds—were designed by the maintainer.

The maintainer also states that some original design images were submitted to Claude AI and that Claude modified those images without the maintainer specifically requesting those modifications.

This is recorded as maintainer-provided information, not independent verification. The reviewed ZIP does not contain the original source images, a Claude conversation/export, or a per-file mapping from original artwork to modified launcher assets. The programmatically synthesized sound code is present in the source archive, but this archive alone does not establish the authorship history of every source line.

## Required evidence and checks before release

1. Preserve the original, unmodified design images in a dated backup.
2. Preserve the source project and its earlier dated backups, including the sound-generation code.
3. Preserve the Claude conversation or export showing which original images were supplied and which edited outputs were returned, if available.
4. Map each launcher/store image in this archive to its original source and any AI-edited version.
5. Review the terms applicable to the Claude account and date of use, and check that the supplied input images did not contain third-party material that cannot be redistributed.
6. Confirm the final launcher/store artwork and source code may be distributed under the intended project license. If any asset's terms differ from the source-code license, document that separately and do not imply Apache-2.0 covers it automatically.
7. Review the complete source tree and test the app before submitting to F-Droid.

## Current conclusion

The inspected candidate ZIP contains launcher artwork and source code that synthesizes in-game tones at runtime through Android `AudioTrack`. No separate audio files are included. The maintainer states that the original designs and game materials were created by the maintainer, but this audit is based on that statement and the inspected archive; it is not independent legal verification or a guarantee that every project file is cleared for F-Droid distribution.
