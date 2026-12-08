# F-Droid readiness audit — Block Master

Audit date: 2026-12-08
Repository: https://github.com/a89785285-dev/Jvfy
Review branch: fdroid-preparation-review

## Current status

NOT READY for official F-Droid submission. This audit separates the maintainer-reported device test from facts that can currently be rebuilt from the public repository.

## Application identity and device test

- The maintainer approved com.blockmaster.game as the intended application ID. Its uniqueness against all existing F-Droid IDs has not yet been independently checked.
- The maintainer reports that a locally prepared APK using that ID installed as an update over the previously installed app.
- The maintainer reports that the updated game opened and that the design, sounds, and gameplay worked correctly.
- The local candidate was prepared by changing only the app module's namespace and applicationId, plus the package declarations in MainActivity.kt and GameView.kt.
- The exact locally tested archive has NOT yet been synchronized into this review branch. Therefore, a clean build from this branch cannot yet reproduce the reported test.

The current main source archive was previously audited with com.example.blockmaster. PR #10 contains an archive named BlockMaster-Android-com-blockmaster-game.zip, while the existing build workflow expects BlockMaster-Android.zip. The PR #10 archive must not be assumed to be the exact later tested candidate. The correct, tested archive must be added under the workflow's exact expected filename and then audited.

## Earlier verified source configuration

The previous inspection of BlockMaster-Android (8).zip found:

- Kotlin Android project under BlockMaster/.
- Android Gradle Plugin: 8.5.2.
- Kotlin Android plugin: 1.9.24.
- Java source/target compatibility: 17.
- Version code: 1.
- Version name: 1.0.
- Min SDK: 24.
- Target SDK: 34.
- No external app libraries declared in the app module.
- No Gradle wrapper included.
- Manifest declares VIBRATE; it did not declare INTERNET or storage permissions.
- Sound effects are generated in app code with Android AudioTrack; no separate MP3/WAV/OGG files were present in that archive.

These details apply to the earlier inspected archive only. Re-check them against the exact final candidate before release.

## Required work before submission

1. Synchronize the tested source: add the exact tested archive to the repository as BlockMaster-Android.zip, or update the workflow and all references consistently. The archive currently uploaded in PR #10 has a different filename.
2. Improve source transparency: publish the complete Android project as directly browsable files in the repository, with all required Kotlin files, resources, manifest, and Gradle configuration. A ZIP-only layout may be workable only if the F-Droid build recipe can reliably extract and build it, but it is harder to review and maintain.
3. Add and verify build tooling: include a suitable Gradle wrapper or define the F-Droid Gradle build configuration. Verify the actual build from a clean checkout.
4. Versioning: confirm the final versionCode and versionName; increment versionCode for subsequent releases.
5. Release build: verify the release variant and confirm the build does not depend on private signing secrets, local machine paths, or proprietary tools. F-Droid builds and signs its own distributed APK.
6. License and asset review: confirm that every code file and every artwork asset can legally be redistributed under its applicable license. The maintainer's ownership statement is not independent proof.
7. Quality and privacy review: review all app behavior, stored data, permissions, network behavior, and possible anti-features. The previous manifest/source scan is preliminary, not a complete runtime audit.
8. Metadata: prepare the app's metadata entry in the separate fdroiddata repository after the canonical source URL, application ID, version/tag, license, and build recipe are settled.
9. Public development history: this GitHub repository was created on 2026-11-10. As of 2026-12-08, its public history is less than three months old. F-Droid's current inclusion policy generally expects at least three months of active public development, unless an applicable exception is accepted.

## Reproducibility clarification

F-Droid's submission guide says reproducible builds are best practice, but they are not a strict requirement for inclusion. A working source-based build recipe is still needed. Reproducibility is strongly recommended, especially before users rely on the app's signing identity.

## Not yet completed

- The exact tested source archive has not been committed to this branch.
- The Android source has not yet been expanded into a browsable repository tree.
- A clean release build from the canonical repository source has not been verified.
- A final F-Droid metadata file has not been linted or built by fdroidserver.
- No official F-Droid submission has been made or accepted.

## Official references

- F-Droid Inclusion Policy: https://f-droid.org/en/docs/Inclusion_Policy/
- Submitting to F-Droid Quick Start Guide: https://f-droid.org/en/docs/Submitting_to_F-Droid_Quick_Start_Guide/
- F-Droid Reproducible Builds: https://f-droid.org/en/docs/Reproducible_Builds/
