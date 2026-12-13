// KMK -->
pluginManagement {
    repositories {
        google()
        // Google mirror of Maven Central first: repo.maven.apache.org
        // rate-limits (429) GitHub-hosted runners, which breaks fork CI.
        maven(url = "https://maven-central.storage-download.googleapis.com/maven2")
        mavenCentral()
        gradlePluginPortal()
    }
}
// KMK <--

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        google()
        // KMK -->
        maven(url = "https://maven-central.storage-download.googleapis.com/maven2")
        // KMK <--
        mavenCentral()
        gradlePluginPortal()
    }
    versionCatalogs {
        create("libs") {
            from(files("../libs.versions.toml"))
        }
        create("mihonx") {
            from(files("../mihon.versions.toml"))
        }
    }
}

rootProject.name = "build-logic"
