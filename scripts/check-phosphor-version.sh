#!/usr/bin/env bash
# Opens an issue when npm has a newer @phosphor-icons/core than PHOSPHOR_VERSION in gradle.properties.
# DRY_RUN=1 only prints what it would do.
set -euo pipefail

current=$(sed -n 's/^PHOSPHOR_VERSION=//p' gradle.properties)
latest=$(curl -fsS https://registry.npmjs.org/@phosphor-icons/core/latest |
  python3 -I -c 'import json,sys; print(json.load(sys.stdin)["version"])')

# The registry answer is untrusted: accept a plain x.y.z only.
if [[ ! "$latest" =~ ^[0-9]+\.[0-9]+\.[0-9]+$ ]]; then
  echo "Unexpected version from npm: $latest" >&2
  exit 1
fi
if [[ "$latest" == "$current" ]]; then
  echo "Phosphor $current is up to date"
  exit 0
fi

title="Phosphor $latest is available"
body="npm has @phosphor-icons/core $latest; this library is on $current.

To update: run \`scripts/update-icons.sh $latest\`, review the release notes and the generated diff, record the new tarball
checksum in \`scripts/phosphor.sha256\`, set \`PHOSPHOR_VERSION\` and \`VERSION_NAME\`, and open a PR."

if [[ "${DRY_RUN:-}" == 1 ]]; then
  echo "Would open: $title"
  exit 0
fi
if [[ $(gh issue list --state open --search "\"$title\" in:title" --json number --jq length) != 0 ]]; then
  echo "Issue already open: $title"
  exit 0
fi
gh issue create --title "$title" --body "$body"
