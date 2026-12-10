#!/usr/bin/env bash
set -uo pipefail

# ktlint forks workers running an embedded Kotlin compiler that calls sun.misc.Unsafe, which JDK 24+ warns about
# (JEP 498). ktlint-gradle offers no way to pass JVM flags to those workers, so drop the noise here instead.
gradle() {
    ./gradlew --console=plain --warn "$@" 2>&1 \
        | { grep -v -e '^WARNING: .*sun\.misc\.Unsafe' -e '^WARNING: Please consider reporting this to the maintainers of class .*\.Unsafe$' || true; }
}

staged=$(git diff --cached --name-only --diff-filter=ACMR -- '*.kt' '*.kts')

# Files with unstaged changes are left alone: formatting them and re-adding would sneak those changes into the commit.
fully_staged=()
while IFS= read -r file; do
    [[ -z "$file" ]] && continue
    if git diff --quiet -- "$file"; then
        fully_staged+=("$file")
    fi
done <<< "$staged"

if (( ${#fully_staged[@]} > 0 )); then
    gradle ktlintFormat -PinternalKtlintGitFilter="$(printf '%s\n' "${fully_staged[@]}")"
    format_status=$?
    git add -- "${fully_staged[@]}"
    # Violations ktlint can't auto-fix were just printed; running check would only repeat them.
    (( format_status != 0 )) && exit "$format_status"
fi

gradle check
