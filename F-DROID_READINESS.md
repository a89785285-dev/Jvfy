# F-Droid readiness audit — Block Master

Audit date: 2026-12-08
Repository: https://github.com/a89785285-dev/Jvfy
Audit branch: fdroid-upload10-audit

## Current status

NOT READY for submission to the official F-Droid repository. This audit includes a direct inspection of the conversation upload `BlockMaster-Android (10).zip`. That upload is not yet confirmed to be the canonical, device-tested release candidate and must not be silently substituted for another archive.

## Latest uploaded archive inspected

Archive: `BlockMaster-Android (10).zip`
Top-level project directory: `BlockMaster/`
Files: 24 entries, including Kotlin Android source, Gradle build files, Android manifest, launcher artwork, and `BlockMaster.html`.

Verified configuration in this archive:

- App label: `Block Master`
- Android namespace: `com.example.blockmaster`
- Application ID: `com.example.blockmaster`
- Version code: `1`
- Version name: `1.0`
- Min SDK: `24`
- Target SDK: `34`
- Compile SDK: `34`
- Android Gradle Plugin: `8.5.2`
- Kotlin Android plugin: `1.9.24`
- Java source/target compatibility: `17`
- No external app libraries are declared in the app module.
- No Gradle Wrapper files are included.
- The manifest declares `VIBRATE`; it does not declare `INTERNET` or storage permissions.
- The launcher activity is exported for the launcher intent and locked to portrait.
- The game implementation is in `GameView.kt`; `MainActivity.kt` creates the view.
- The archive includes launcher image resources and a `BlockMaster.html` file.

This was a static archive inspection only. No Android build, release build, runtime test, dependency resolution, or APK verification was performed in this environment.

## Application ID conflict — blocking

The maintainer previously approved `com.blockmaster.game` and reported that a locally prepared candidate using that ID installed as an update over the prior installation. That reported candidate was prepared by changing the app module namespace/applicationId and the package declarations in the two Kotlin source files.

However, the newly uploaded `BlockMaster-Android (10).zip` still declares `com.example.blockmaster` in both namespace and applicationId, and its Kotlin files use the `com.example.blockmaster` package.

Therefore this upload is not the reported tested `com.blockmaster.game` candidate. Do not publish it or create a release tag as-is. Reconcile this identity conflict using the maintainer-approved tested candidate before preparing a release. Do not change gameplay, visuals, sound, scoring, or assets as part of that correction.

## Remaining work before official submission

1. Confirm the canonical release source: the archive that the maintainer actually tested and approved for update installation.
2. Ensure the canonical source uses the approved stable application ID `com.blockmaster.game` consistently in Gradle namespace/applicationId and Kotlin package declarations, without altering game behavior.
3. Synchronize that exact source into GitHub under the filename expected by the repository's build workflow, or update the workflow and references together.
4. Publish the full Android source tree directly in the repository so reviewers can inspect it; retain the original archive as an immutable reference if desired.
5. Provide a pinned command-line build path. The inspected archive has no Gradle Wrapper. A wrapper is not the only possible F-Droid build approach; the F-Droid metadata can specify a compatible Gradle version. Verify the selected approach from a clean checkout.
6. Verify both debug and release builds from the canonical source. The current environment did not execute either build.
7. Confirm versionCode/versionName and create a matching version tag only after the exact release candidate is verified.
8. Complete per-file license/provenance review for code, launcher artwork, and all other assets. A repository license does not automatically cover material whose redistribution rights are not established.
9. Perform real-device testing of the exact canonical release candidate and review privacy, permissions, network behavior, and possible anti-features.
10. Prepare and lint the F-Droid metadata entry in `fdroiddata` only after the source URL, stable ID, release tag, license, and build recipe are final.
11. Public development history began on 2026-11-10. As of 2026-12-08 it is less than three months old; F-Droid's policy generally expects at least three months of active public development unless an accepted exception applies.

## Reproducibility clarification

F-Droid's quick-start guide describes reproducible builds as best practice, not an absolute prerequisite for inclusion. A working source-based build recipe and source transparency are still essential. Reproducibility should be pursued before users rely on the app's signing identity.

## Explicit non-goals

- No game source, design, gameplay, scoring, sounds, or assets were modified during this audit.
- No application ID was changed in the uploaded archive.
- No APK or release was created.
- No F-Droid submission was made.
- No pull request was merged into `main`.

## Official references

- https://f-droid.org/en/docs/Inclusion_Policy/
- https://f-droid.org/en/docs/Submitting_to_F-Droid_Quick_Start_Guide/
- https://f-droid.org/en/docs/Reproducible_Builds/
