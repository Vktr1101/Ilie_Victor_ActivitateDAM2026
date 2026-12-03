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
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Ilie_Victor_ActivitateDAM2026"
include(":app")
include(":app:lab2")
include(":app:lab3")
include(":app:lab3:lab4")
include(":app:pregatire-test")
include(":app:pregatire-test:pregatire-test1")
include(":app:pregatire-test:pregatire-test2")
include(":app:lab8")
include(":app:lab8:lab8-redo")
include(":app:lab10")
