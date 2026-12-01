## Advent of Code Solutions in Kotlin

[![license](https://img.shields.io/github/license/colinodell/advent-kotlin)]()
[![Build](https://github.com/colinodell/advent-kotlin/actions/workflows/build.yml/badge.svg)](https://github.com/colinodell/advent-kotlin/actions/workflows/build.yml)

My [Advent of Code](https://adventofcode.com) solutions written in Kotlin, one Gradle subproject per year:

| Year | Notes |
|---|---|
| [2021](2021) | Imported from [colinodell/advent-2021](https://github.com/colinodell/advent-2021) |
| [2022](2022) | Imported from [colinodell/advent-2022](https://github.com/colinodell/advent-2022) |
| [2023](2023) | Imported from [colinodell/advent-2023](https://github.com/colinodell/advent-2023) |
| [2024](2024) | Imported from [colinodell/advent-2024](https://github.com/colinodell/advent-2024) |
| [2025](2025) | Imported from [colinodell/advent-2025](https://github.com/colinodell/advent-2025) |
| [2026](2026) | |

Each year's original commit history (and timestamps) is preserved.

AI (Claude Code) was used to combine the separate yearly repositories into this one: grafting their histories together, modernizing the build, and merging the shared helpers into the `common` module, which included small mechanical updates such as renames, imports and reformatting. All puzzle solutions and their implementations are my own original work and were not written by AI.

### Getting started

The only prerequisite is [mise](https://mise.jdx.dev), which installs the JDK. The Gradle wrapper handles everything else.

```bash
mise install
./gradlew test            # every year
./gradlew :2025:test      # a single year
mise run day 3            # one day (current year); add -w to re-run on save
./gradlew ktlintFormat    # auto-fix style
```

Copyright &copy; 2021-2026 by Colin O'Dell.
