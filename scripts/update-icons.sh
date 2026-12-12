#!/bin/sh
# Regenerates the icons from a Phosphor release: ./scripts/update-icons.sh 2.1.1
# Downloads @phosphor-icons/core from npm, checks the tarball against scripts/phosphor.sha256, then runs the generator.
# For a new Phosphor version, put its tarball SHA-256 in scripts/phosphor.sha256 first (from `npm view @phosphor-icons/core@X dist.integrity`
# or by downloading and reviewing it), and set PHOSPHOR_VERSION in gradle.properties.
set -eu
version="$1"
root="$(cd "$(dirname "$0")/.." && pwd)"
expected="$(grep " $version\$" "$root/scripts/phosphor.sha256" | cut -d' ' -f1)"
[ -n "$expected" ] || { echo "no checksum for $version in scripts/phosphor.sha256" >&2; exit 1; }
work="$(mktemp -d)"
trap 'rm -rf "$work"' EXIT
curl -sfL -o "$work/core.tgz" "https://registry.npmjs.org/@phosphor-icons/core/-/core-$version.tgz"
actual="$(shasum -a 256 "$work/core.tgz" | cut -d' ' -f1)"
[ "$actual" = "$expected" ] || { echo "checksum mismatch for $version: $actual" >&2; exit 1; }
tar -xzf "$work/core.tgz" -C "$work"
"$root/gradlew" -p "$root" :generator:run --quiet --args="$work/package/assets $version \
$root/phosphor-compose/src/commonMain/kotlin/generated $root/showcase/shared/src/commonMain/kotlin/generated"
