rootProject.name = "advent-2026"

plugins {
    id("org.danilopianini.gradle-pre-commit-git-hooks") version "2.1.27"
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
