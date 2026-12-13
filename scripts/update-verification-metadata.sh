#!/usr/bin/env bash
# Regenerates gradle/verification-metadata.xml (SHA-256 of every dependency and plugin) after adding or bumping one.
# Run on a Mac: the iOS targets only resolve there. Review the diff: every new checksum is a new artefact you now trust.
set -euo pipefail
cd "$(dirname "$0")/.."

if [[ "$(uname)" != Darwin ]]; then
  echo "Run on macOS, or the iOS dependencies drop out of the file." >&2
  exit 1
fi

rm -f gradle/verification-metadata.xml
# --refresh-dependencies re-downloads the .pom and .module files: from a warm cache Gradle records only the ones it
# reads, and a runner with an empty cache reads others. Pass 1: everything this Mac builds.
./gradlew --write-verification-metadata sha256 --refresh-dependencies --no-configuration-cache --console=plain \
  build :phosphor-compose:publishToMavenLocal
# Pass 2: the per-OS artefacts the Linux runner and Windows download instead (Compose desktop, Skiko, Kotlin/Native,
# aapt2). Gradle adds them to the file written by pass 1.
aapt2=$(sed -n 's/.*name="aapt2" version="\([^"]*\)".*/\1/p' gradle/verification-metadata.xml | head -1)
./gradlew --write-verification-metadata sha256 --refresh-dependencies --init-script scripts/all-desktop-os.init.gradle.kts \
  --no-configuration-cache --console=plain -Paapt2Version="$aapt2" \
  :showcase:desktop:resolveAllDesktopOs :phosphor-compose:resolveAllNativeHosts :showcase:android:resolveAllAapt2
echo "Done: review git diff gradle/verification-metadata.xml"
