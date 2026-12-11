pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://maven.neoforged.net/releases")
        maven("https://maven.fabricmc.net/")
        maven("https://maven.kikugie.dev/releases")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("dev.kikugie.stonecutter") version "0.10.1"
}

rootProject.name = "food_api"

stonecutter {
    create(rootProject) {
        versions(
            "1.20.1-forge" to "1.20.1",
            "1.20.1-fabric" to "1.20.1",
            "1.21.1-neoforge" to "1.21.1",
            "1.21.1-fabric" to "1.21.1",
            "1.21.3-neoforge" to "1.21.3",
            "1.21.3-fabric" to "1.21.3",
            "1.21.4-neoforge" to "1.21.4",
            "1.21.4-fabric" to "1.21.4",
            "1.21.5-neoforge" to "1.21.5",
            "1.21.5-fabric" to "1.21.5",
            "1.21.8-neoforge" to "1.21.8",
            "1.21.8-fabric" to "1.21.8",
            "1.21.10-neoforge" to "1.21.10",
            "1.21.10-fabric" to "1.21.10",
            "1.21.11-neoforge" to "1.21.11",
            "1.21.11-fabric" to "1.21.11",
            "26.1.2-neoforge" to "26.1.2",
            "26.1.2-fabric" to "26.1.2",
            "26.2-neoforge" to "26.2",
            "26.2-fabric" to "26.2",
            "26.3-neoforge" to "26.3",
            "26.3-fabric" to "26.3",
        )
        vcsVersion = "1.21.1-neoforge"
        mapBuilds { _, node -> "build.${node.project.substringAfterLast('-')}.gradle" }
    }
}
