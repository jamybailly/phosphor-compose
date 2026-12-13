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
./gradlew --write-verification-metadata sha256 --init-script scripts/all-desktop-os.init.gradle.kts \
  --no-configuration-cache --console=plain \
  build :phosphor-compose:publishToMavenLocal :showcase:desktop:resolveAllDesktopOs :phosphor-compose:resolveAllNativeHosts
echo "Done: review git diff gradle/verification-metadata.xml"
