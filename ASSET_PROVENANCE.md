# Asset provenance audit — BLOCK MASTER

Audit date: 2026-12-08  
Candidate archive reviewed: `BlockMaster-Android (8).zip`

## Scope

This review covers only the files present in the candidate Android archive. It is not a complete audit of any older/original game archive, external repository content, or assets not included in this ZIP.

## Inventory found

The archive contains 13 raster image files, all used as launcher artwork or store artwork:

- `ic_launcher-playstore.png`
- `app/src/main/res/drawable-nodpi/ic_launcher_bg.png`
- `app/src/main/res/drawable-nodpi/ic_launcher_fg.png`
- Launcher icon density variants under `app/src/main/res/mipmap-hdpi/`, `mipmap-mdpi/`, `mipmap-xhdpi/`, `mipmap-xxhdpi/`, and `mipmap-xxxhdpi/`

The archive contains no separate font, audio, or video files. The Android manifest declares the VIBRATE permission. The app module currently declares no external app libraries.

## Provenance information supplied by the maintainer

The maintainer states that the original game designs and source artwork were created by the maintainer, then supplied to Claude AI. Claude modified some supplied images without the maintainer specifically requesting those modifications.

This is recorded as maintainer-provided information. The archive alone does not contain the original source images, Claude conversation/export, or a per-file mapping from original artwork to modified launcher assets. Therefore, this audit cannot independently verify the image-generation/editing history or the applicable terms for each resulting image.

## Required evidence and checks before release

1. Preserve the original, unmodified design images in a dated backup.
2. Preserve the Claude conversation or export showing which original images were supplied and which edited outputs were returned, if available.
3. Map each launcher/store image in this archive to its original source and any AI-edited version.
4. Review the terms applicable to the Claude account and date of use, and check that the supplied input images did not contain third-party material that cannot be redistributed.
5. Confirm the final launcher/store artwork may be redistributed under the license stated for the project. If the artwork's terms differ from the source-code license, document that separately and do not imply Apache-2.0 covers it automatically.
6. Re-run this inventory against the complete source repository and the original game archive before submitting to F-Droid.

## Current conclusion

**No obvious embedded font, audio, or video assets were found in this candidate archive.** The launcher artwork requires provenance documentation and a terms review. This limited archive review does not establish that every project asset is cleared for F-Droid distribution.
