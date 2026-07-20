@file:Suppress("UnstableApiUsage")

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "AILifeOS"

include(":app")

include(":core:common")
include(":core:designsystem")
include(":core:database")
include(":core:network")
include(":core:security")

include(":domain")
include(":data")

include(":feature:auth")
include(":feature:home")
include(":feature:notes")
include(":feature:tasks")
include(":feature:aiassistant")
include(":feature:search")
include(":feature:profile")
include(":feature:settings")
