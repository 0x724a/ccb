import org.gradle.internal.declarativedsl.project.projectEvaluationSchema

pluginManagement {
    repositories {
        mavenLocal()
        mavenCentral()
        gradlePluginPortal()
        maven("https://files.minecraftforge.net/maven/") { name = "Forge" }
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        maven("https://maven.neoforged.net/releases/") { name = "NeoForged" }
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie" }
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
        maven("https://maven.parchmentmc.org") { name = "ParchmentMC" }
        maven("https://maven.wagyourtail.xyz/snapshots") { name = "Unimined" }
        maven("https://repo.spongepowered.org/maven/") { name = "Mixin" }
        maven("https://maven.architectury.dev/") { name = "Architectury" }
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "+"/*"0.9.0"*/
    id("dev.kikugie.stonecutter") version "0.9-alpha.7"/*"0.8-alpha.12"*/
}

stonecutter {

    create(rootProject) {
        fun match(version: String, vararg loaders: String) = loaders.forEach {
            version(
                "$version+$it",
                version
            ).buildscript = "build.$it.gradle.kts"
            /*branch("api") {
                version(
                    "$version+$it",
                    version
                ).buildscript = "build.$it.gradle.kts"
            }*/
        }

        fun matchExtra(version: String, arg: String, vararg loaders: String) = loaders.forEach {
            version(
                "${version}$${arg}+$it",
                version
            ).buildscript = "build.$it.gradle.kts"
        }

        match("1.18.2", "fabric")
        match("1.20.1", "legacyforge", "fabric")
        match("1.21.1", "fabric", "neoforge")
        match("1.21.3", "neoforge")
        match("1.21.4", "fabric", "neoforge")
        match("1.21.5", "fabric", "neoforge")
        match("1.21.11", "neoforge", "fabric")
        match("26.1", "neoforge")
        vcsVersion = "1.21.1+neoforge"
    }
}
