rootProject.name = "phosphor-compose"

pluginManagement {
    repositories {
        google { content { includeGroupByRegex("(com\\.android|com\\.google|androidx)(\\..*)?") } }
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        mavenCentral()
        google { content { includeGroupByRegex("(com\\.android|com\\.google|androidx)(\\..*)?") } }
    }
}

include(
    // Published library.
    ":phosphor-compose",
    // Tooling and demo, never published.
    ":generator",
    ":showcase:shared",
    ":showcase:desktop",
    ":showcase:android",
)
