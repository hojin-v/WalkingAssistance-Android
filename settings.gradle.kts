pluginManagement {
    repositories {
        google()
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

rootProject.name = "WalkingAssistanceAndroid"
include(
    ":app",
    ":core:common",
    ":core:designsystem",
    ":core:network",
    ":core:database",
    ":feature:auth",
    ":feature:walker",
    ":feature:guardian"
)
