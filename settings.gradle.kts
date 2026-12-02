rootProject.name = "advent-kotlin"

include("common", "2021", "2022", "2023", "2024", "2025", "2026")

plugins {
    id("org.danilopianini.gradle-pre-commit-git-hooks") version "2.1.27"
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

gitHooks {
    preCommit {
        from {
            """
            ./gradlew check
            """.trimIndent()
        }
    }
    createHooks(true)
}
