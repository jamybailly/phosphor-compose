# phosphor-compose — agent guide

Source of truth for every coding agent and for humans. `CLAUDE.md` only imports it.

Unofficial Compose Multiplatform library of the Phosphor icons (MIT). Group `com.jamybailly`, artifact `phosphor-compose`.
Used by DashyCurve (`jamybailly/DashyCurve`); private until its first Maven Central release.

## Commands
- JDK 25 (`export JAVA_HOME=$(/usr/libexec/java_home -v 25)`), Android SDK (platform `android-37.2`), Node.js with npm,
  Xcode for Apple targets.
- Build and every check: `./gradlew build`. Format: `./gradlew ktlintFormat`.
- Regenerate the icons: `scripts/update-icons.sh <phosphor-version>` (downloads the npm package, checks its SHA-256,
  runs `:generator`). Commit the generated code with the new version in `gradle.properties` and `scripts/phosphor.sha256`.
- Desktop showcase: `./gradlew :showcase:desktop:run`. Android showcase: `./gradlew :showcase:android:installDebug`.
  iOS showcase: open `showcase/ios/iosApp.xcodeproj` in Xcode and run on a simulator (the build phase runs Gradle; a device
  needs `TEAM_ID` in `showcase/ios/Configuration/Config.xcconfig`).
- Local publication test: `./gradlew :phosphor-compose:publishToMavenLocal`.

## Rules
- Never edit `phosphor-compose/src/commonMain/kotlin/generated/`: change the generator and regenerate.
- Dependencies are verified against SHA-256 checksums in `gradle/verification-metadata.xml`. After adding or bumping a
  dependency (Dependabot PRs included), run `scripts/update-verification-metadata.sh` on a Mac and review the diff: a
  build with an unknown or changed artefact fails.
- Only `:phosphor-compose` is published. `:generator` and `:showcase:*` never get the publish plugin.
- Keep the README's "not affiliated with Phosphor Icons" line and both copyright lines in `LICENSE`.
- Code, comments, docs and commit messages in English. Conventional Commits, subject ≤ 72 chars.
- **No co-author and no AI attribution, ever** (commits, PRs, releases). `.githooks/commit-msg` rejects them; run
  `git config core.hooksPath .githooks` after cloning.
- Work on a branch and open a PR; never push to `main` after the initial commit. No secret in the repo or CI logs: the
  signing key and Sonatype token live in GitHub secrets only.
- Versions only in `gradle/libs.versions.toml`, kept equal to DashyCurve's toolchain. Ask the maintainer before adding a
  dependency.
