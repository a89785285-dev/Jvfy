# F-Droid readiness audit

Audit date: 2026-12-08  
Repository: https://github.com/a89785285-dev/Jvfy  
Preparation branch: `fdroid-preparation`  
Candidate Android source: `BlockMaster-Android.zip` in the repository, compared with the maintainer-uploaded `BlockMaster-Android (8).zip`.

## Current status

**Not ready for submission to the official F-Droid repository yet.** This audit records what was inspected and what remains; it does not claim acceptance or a successful F-Droid build.

## Verified from the candidate source

- The Android project is stored in the repository as a ZIP archive. The archive contains a Kotlin Android project under `BlockMaster/`, including Gradle Kotlin build files, an Android manifest, `MainActivity.kt`, `GameView.kt`, and launcher artwork.
- Android build configuration:
  - application ID and namespace: `com.example.blockmaster`
  - version code: `1`
  - version name: `1.0`
  - min SDK: `24`
  - target SDK: `34`
  - Android Gradle Plugin: `8.5.2`
  - Kotlin Android plugin: `1.9.24`
  - Java source/target compatibility: `17`
- The app module declares no external app libraries.
- The candidate archive does not include a Gradle wrapper.
- The manifest declares `VIBRATE`; it does not declare `INTERNET` or storage permissions. A source scan of the included `GameView.kt` found no networking client/API references. This is a source-level check, not a runtime network audit.
- The app label is `Block Master`; the launcher activity is exported for the launcher intent and the activity is locked to portrait orientation.
- Sound effects are generated in app code with Android `AudioTrack`; no separate MP3/WAV/OGG files are present in the inspected archive. See [ASSET_PROVENANCE.md](ASSET_PROVENANCE.md).
- The preparation branch contains an Apache License 2.0 file and the README identifies the project as `Apache-2.0`. The maintainer has stated that the code, icon, images, and game materials are their own. These are maintainer statements, not independent legal verification; third-party origin and redistribution rights must still be checked for each item.
- The existing GitHub Actions workflow unpacks the ZIP and runs `assembleDebug`, then uploads a debug APK. It is not a signed release build and is not an F-Droid build.
- No Gradle wrapper is included, and the current workflow installs Gradle 8.7 separately.
- The repository's current README and branch history include earlier native-port notes. Those notes must not be mistaken for proof that this candidate ZIP has passed all native-port tests.

## Required work before submission

1. **Application ID:** choose and approve a stable unique application ID. The current `com.example.blockmaster` is a placeholder-style identifier. No ID has been changed; changing it affects app identity and future updates.
2. **Source layout:** publish the complete Android source tree directly in the repository, including required resources, instead of relying only on a ZIP archive. Preserve the archive as an untouched reference if desired.
3. **Build reproducibility:** define a pinned, documented build recipe compatible with F-Droid's build server. Add and verify a Gradle wrapper or specify a verified F-Droid Gradle build configuration; do not assume the current GitHub Actions debug build proves reproducibility.
4. **Release configuration:** verify release variant, versioning, manifest metadata, and that the build needs no signing secrets or local machine paths. F-Droid must build and sign its own APK.
5. **Asset and dependency audit:** document the origin/license for each icon and image and check all build tools and dependencies. Do not assume Apache-2.0 automatically covers every asset.
6. **Quality testing:** install and test the exact release candidate on real devices and supported Android versions. No real-device test evidence was supplied in this audit.
7. **Privacy and policy review:** review all app behavior, data storage, permissions, network behavior, and possible anti-features. The current manifest/source scan is preliminary, not a complete runtime privacy audit.
8. **F-Droid metadata:** prepare the separate `fdroiddata` metadata entry only after the source URL, version/tag, license, build recipe, categories, summary, and description are settled.
9. **Public development history:** the repository was created on 2026-11-10. As of 2026-12-08, it has not yet been public for three months. F-Droid policy generally expects at least three months of active public development unless an exception is accepted by maintainers.

## Owner decisions still pending

- Approve the final unique application ID. A possible value discussed earlier was `com.blockmaster.game`, but it has **not** been applied or treated as approved.
- Confirm the final public release version and tag after testing.
- Confirm the source-tree publication approach. No game source, artwork, sounds, scoring, or gameplay has been modified as part of this documentation audit.

## Non-goals for this preparation

- No game source, scoring, visuals, gameplay, sounds, or assets are changed by this audit.
- No release is created and no APK is represented as F-Droid-ready.
- No application ID or app behavior is changed without the owner's explicit approval.
- The pull request remains a draft and is not merged into `main`.

## Official references

- [F-Droid Inclusion Policy](https://f-droid.org/en/docs/Inclusion_Policy/)
- [Submitting to F-Droid Quick Start Guide](https://f-droid.org/en/docs/Submitting_to_F-Droid_Quick_Start_Guide/)
- [F-Droid Reproducible Builds](https://f-droid.org/en/docs/Reproducible_Builds/)
