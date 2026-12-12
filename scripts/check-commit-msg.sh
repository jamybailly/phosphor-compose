#!/bin/sh
# Usage: check-commit-msg.sh <file with the commit message>
# Fails when the message has an AI/co-author attribution or a subject that is not a Conventional Commit of 72 chars max.
msg_file="$1"
# Drop what `git commit -v` appends below the scissors line, then the comment lines of the editor template.
body=$(sed '/^# -* >8 -*$/,$d' "$msg_file" | grep -v '^#')
subject=$(printf '%s\n' "$body" | sed -n '1p')

# Attribution trailers and footers only: naming a tool in prose ("docs: update CLAUDE.md") stays allowed.
if printf '%s\n' "$body" | grep -Eiq '^co-authored-by:|generated (with|by) |noreply@anthropic\.com|^🤖'; then
  echo "commit-msg: AI or co-author attribution is not allowed (AGENTS.md, ADR 0006)." >&2
  exit 1
fi

case "$subject" in
  "Merge branch "*|"Merge pull request "*|"Merge remote-tracking branch "*|'Revert "'*|"fixup! "*|"squash! "*) exit 0 ;;
esac

if ! printf '%s\n' "$subject" | grep -Eq '^(feat|fix|chore|docs|refactor|test|ci|perf|build|style|revert)(\([a-z0-9._/-]+\))?!?: .+'; then
  echo "commit-msg: subject must follow Conventional Commits, e.g. 'feat(dashboard): add widget resize'." >&2
  exit 1
fi

# Characters, not bytes: an accent or an emoji counts as one.
length=$(printf '%s' "$subject" | LC_ALL=C.UTF-8 wc -m | tr -d ' ')
if [ "$length" -gt 72 ]; then
  echo "commit-msg: subject is $length chars, 72 max." >&2
  exit 1
fi
