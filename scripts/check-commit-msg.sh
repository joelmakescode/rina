#!/usr/bin/env bash
# Prüft Commit-Nachrichten nach Conventional Commits (https://www.conventionalcommits.org/de/).
#
#   <typ>(<optionaler bereich>)!: <beschreibung>
#   Beispiele:  feat(starteritem): give sword only on first join
#               fix: pin paper-api to build 252
#               docs!: rewrite README
#
# Aufruf:
#   scripts/check-commit-msg.sh --file <datei>         eine Nachricht prüfen (vom commit-msg-Hook genutzt)
#   scripts/check-commit-msg.sh --range <von> <bis>    alle Commits im Bereich prüfen (von der Pipeline genutzt)
set -euo pipefail

TYPES="feat|fix|docs|style|refactor|perf|test|build|ci|chore|revert"
PATTERN="^(${TYPES})(\([a-z0-9-]+\))?!?: .+"
MAX_LENGTH=72

check_subject() {
    local subject="$1"
    local label="$2"

    # Von Git selbst erzeugte Nachrichten durchlassen
    if [[ "$subject" =~ ^(Merge|Revert\ \"|fixup!|squash!) ]]; then
        return 0
    fi

    if [[ ! "$subject" =~ $PATTERN ]]; then
        echo "✗ ${label}: \"${subject}\""
        echo "  Erwartet: <typ>(<bereich>): <beschreibung>   Typen: ${TYPES//|/, }"
        return 1
    fi

    if (( ${#subject} > MAX_LENGTH )); then
        echo "✗ ${label}: erste Zeile hat ${#subject} Zeichen (maximal ${MAX_LENGTH})"
        return 1
    fi

    return 0
}

case "${1:-}" in
    --file)
        # Erste Zeile, die kein Git-Kommentar ist
        subject="$(grep -v '^#' "$2" | head -n 1)"
        check_subject "$subject" "Commit-Nachricht"
        ;;
    --range)
        failed=0
        while read -r sha; do
            subject="$(git log -1 --format=%s "$sha")"
            check_subject "$subject" "${sha:0:7}" || failed=1
        done < <(git rev-list "$2..$3")
        exit "$failed"
        ;;
    *)
        echo "Aufruf: $0 --file <datei> | --range <von> <bis>" >&2
        exit 2
        ;;
esac
