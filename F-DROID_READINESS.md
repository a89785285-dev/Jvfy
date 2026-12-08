# F-Droid readiness audit

Audit date: 2026-12-08  
Repository: https://github.com/a89785285-dev/Jvfy  
Candidate Android source: `BlockMaster-Android.zip` (the uploaded `BlockMaster-Android (8).zip`)

## Current status

**Not ready for submission to the official F-Droid repository yet.** This file records verified blockers; it does not claim that F-Droid will accept the app.

### Verified from the repository and candidate source

- The default branch currently stores the Android project as a ZIP archive rather than as a normal, directly browsable Android source tree.
- The archive contains a Kotlin Android project under `BlockMaster/`, including Gradle Kotlin build files, an Android manifest, `MainActivity.kt`, `GameView.kt`, and launcher artwork.
- The Android Gradle configuration currently declares:
  - application ID: `com.example.blockmaster`
  - version code: `1`
  - version name: `1.0`
  - min SDK: `24`
  - target SDK: `34`
  - Android Gradle Plugin: `8.5.2`
  - Kotlin Android plugin: `1.9.24`
- The Android module declares no external app dependencies in its current `app/build.gradle.kts`.
- The candidate archive does not include a Gradle wrapper.
- The preparation branch contains an Apache License 2.0 `LICENSE` file and identifies the project license as `Apache-2.0` in the README. The owner states that BLOCK MASTER was built from scratch. This statement is not independent legal verification; ownership and redistribution rights for each included third-party asset must still be checked separately.
- The existing GitHub Actions workflow unpacks the ZIP and runs `assembleDebug`; it uploads a debug APK artifact. A successful debug build is not an F-Droid release or an F-Droid compliance result.
- The current Android application ID is a generic `com.example` ID and should be replaced with a stable, unique ID chosen by the project owner before publication. Do not change it without the owner's approval because changing it later affects app identity and updates.

## Required decisions and work

1. **Stable application ID:** the owner must approve a unique application ID. The current `com.example.blockmaster` is a placeholder-style identifier.
2. **Source layout:** publish the actual Android source tree directly in the repository, not only as a ZIP. Keep the ZIP as an optional archival snapshot if desired.
3. **Build reproducibility:** provide a documented command-line build path and pinned build tooling compatible with F-Droid's build environment. Add a Gradle wrapper or an F-Droid-compatible build recipe after validating the chosen toolchain.
4. **Release configuration:** confirm versioning, release variant, manifest metadata, and that no signing secrets or local machine paths are required to build from source.
5. **Asset and dependency audit:** identify the origin and license of the icon/artwork and verify every dependency and build tool is acceptable under F-Droid policy. Do not assume an asset is distributable merely because it is present in the project.
6. **Quality and policy review:** test the installed app on real devices, verify the described functionality, and check privacy, permissions, network behavior, and any anti-features.
7. **F-Droid metadata:** prepare the separate `fdroiddata` metadata entry (summary, description, license identifier, source URL, build recipe, categories, and version information) only after the above facts are settled.
8. **Public development history:** the repository was created on 2026-11-10. As of this audit date it has not yet been public for three months. F-Droid's policy generally expects at least three months of active public development unless an exception applies; maintainers decide whether an exception is justified.

## Non-goals for this preparation

- No game source, scoring, visuals, gameplay, or assets are changed by this audit document.
- No release is created and no APK is represented as F-Droid-ready.
- No application ID or app behavior is changed without the owner's approval.

## Official references

- [F-Droid Inclusion Policy](https://f-droid.org/en/docs/Inclusion_Policy/)
- [Submitting to F-Droid Quick Start Guide](https://f-droid.org/en/docs/Submitting_to_F-Droid_Quick_Start_Guide/)
- [F-Droid Reproducible Builds](https://f-droid.org/en/docs/Reproducible_Builds/)
