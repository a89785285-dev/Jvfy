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

No separate font, audio, or video files were found in this particular ZIP archive. This finding applies only to the archive inspected; it does not mean that the game itself has no sounds. The maintainer confirms that the game includes sounds.

The Android manifest declares the VIBRATE permission. The app module currently declares no external app libraries.

## Provenance information supplied by the maintainer

The maintainer states that the original game designs and source artwork were created by the maintainer, and that all materials they consider part of the game—including visual assets and sounds—were designed by the maintainer.

The maintainer also states that some original design images were submitted to Claude AI and that Claude modified those images without the maintainer specifically requesting those modifications.

This is recorded as maintainer-provided information, not independent verification. The reviewed ZIP does not contain the original source images, the game's audio files, a Claude conversation/export, or a per-file mapping from original artwork to modified launcher assets. Therefore, this audit cannot independently verify the origin of each asset or the applicable terms for each AI-assisted output.

## Required evidence and checks before release

1. Preserve the original, unmodified design images in a dated backup.
2. Preserve original audio/sound source files and dated backups.
3. Preserve the Claude conversation or export showing which original images were supplied and which edited outputs were returned, if available.
4. Map each launcher/store image in this archive to its original source and any AI-edited version.
5. Review the terms applicable to the Claude account and date of use, and check that the supplied input images did not contain third-party material that cannot be redistributed.
6. Confirm the final launcher/store artwork and sounds may be redistributed under the intended project license. If any asset's terms differ from the source-code license, document that separately and do not imply Apache-2.0 covers it automatically.
7. Re-run this inventory against the complete source repository and the original game archive that contains the in-game sound assets before submitting to F-Droid.

## Current conclusion

The inspected candidate ZIP contains launcher artwork but no separate audio files. The maintainer states that the game includes sounds and that those sounds were designed by the maintainer; the audio files were simply not present in this particular archive, so they remain unaudited here. The launcher artwork also requires source mapping and a terms review. This limited archive review does not establish that every project asset is cleared for F-Droid distribution.
