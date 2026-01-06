import java.time.LocalDateTime

plugins {
    id("net.neoforged.moddev.legacyforge")
    id ("dev.kikugie.postprocess.jsonlang")
    id("me.modmuss50.mod-publish-plugin")
    id("dev.kikugie.fletching-table.neoforge")
    id("maven-publish")
}

tasks.named<ProcessResources>("processResources") {
    fun prop(name: String) = project.property(name) as String

    val props = HashMap<String, String>().apply {
        this["version"] = prop("mod.version")
        this["minecraft"] = prop("deps.minecraft")
        this["modid"] = prop("mod.id")
        this["modname"] = prop("mod.name")
        this["displayurl"] = prop("display.url")
        this["authors"] = prop("display.authors")
        this["description"] = prop("display.description_base") + "\nMod run as ${prop("deps.minecraft")}"
        this["license"] = prop("display.license")
        this["license_text"] = prop("display.license_text")
        this["issues_track"] = prop("display.issues_track")
        this["update_json_url"] = prop("display.update_json_url")
        this["credits"] = prop("display.credits")
    }

    filesMatching(listOf("fabric.mod.json", "META-INF/neoforge.mods.toml", "META-INF/mods.toml")) {
        expand(props)
    }
}

fletchingTable {
    accessConverter.register(sourceSets["main"]) {
        // Access widener file relative to `src/main/resources`
    }
    j52j.register("main") {
        extension("json", "assets/**/*.json5")
        extension("mcmeta", "pack.json5")
    }
}

version = "${property("mod.version")}+${property("deps.minecraft")}-forge"
base.archivesName = property("mod.id") as String

jsonlang {
    languageDirectories = listOf("assets/${property("mod.id")}/lang")
    prettyPrint = true
}

legacyForge {
    version = "${property("deps.minecraft")}" + "-" + "${property("deps.forge")}"
    validateAccessTransformers = true

    if (hasProperty("deps.parchment")) parchment {
        val (mc, ver) = (property("deps.parchment") as String).split(':')
        mappingsVersion = ver
        minecraftVersion = mc
    }

    accessTransformers {
        accessTransformers.from("../../src/main/resources/META-INF/${property("deps.minecraft")}-accesstransformer.cfg")
    }

    runs {
        register("client") {
            gameDirectory = file("run/")
            client()
            systemProperty("forge.enabledGameTestNamespaces", "${property("mod.id")}")
        }
        register("server") {
            gameDirectory = file("run/")
            server()
            systemProperty("forge.enabledGameTestNamespaces", "${property("mod.id")}")
        }
        register("gameTestServer") {
            type = "gameTestServer"
            systemProperty("forge.enabledGameTestNamespaces", "${property("mod.id")}")
        }
    }

    mods {
        register(property("mod.id") as String) {
            sourceSet(sourceSets["main"])
        }
    }
    sourceSets["main"].resources.srcDir("src/main/generated")


}



mixin {
    add(sourceSets["main"], "ccbtweaks.refmap.json")
    config ("base-ccbtweaks.mixins.json") // This can be done for multiple configs
    config ("neoforge-ccbtweaks.mixins.json")
}

repositories {
    mavenCentral()
    maven(url = "https://maven.parchmentmc.org") {
        name = "ParchmentMC"
    }
    mavenLocal()
    maven(url = "https://raw.githubusercontent.com/Fuzss/modresources/main/maven/") {
        name = "Fuzs Mod Resources"
    }
    maven(url = "https://maven.izzel.io/releases/") {
        name = "IzzelAliz Maven"
    }
    maven { url = uri("https://maven.bawnorton.com/releases") }

    // Mirror
    maven { url = uri("https://maven.enjarai.dev/mirrors") }
}

dependencies {
    annotationProcessor("com.github.bawnorton.mixinsquared:mixinsquared-common:${property("deps.mixinsquared")}")?.let { compileOnly(it) }
    jarJar("com.github.bawnorton.mixinsquared:mixinsquared-forge:${property("deps.mixinsquared")}")?.let { implementation(it) }

    annotationProcessor ("org.spongepowered:mixin:0.8.5:processor")
    implementation("io.github.llamalad7:mixinextras-neoforge:0.5.2")
    jarJar("io.github.llamalad7:mixinextras-neoforge:0.5.2")

    if (hasProperty("deps.modernui")){

        implementation("com.moulberry:mixinconstraints:1.0.9")?.let { jarJar(it) }

        modImplementation("icyllis.modernui:ModernUI-Forge:${property("deps.minecraft")}-${property("deps.modernuimc")}")
        compileOnly("icyllis.modernui:ModernUI-Core:${property("deps.modernui")}") {
            exclude(group = "org.slf4j", module = "slf4j-api")
            exclude(group = "org.apache.logging.log4j", module = "log4j-core")
            exclude(group = "org.apache.logging.log4j", module = "log4j-api")
            exclude(group = "com.google.code.findbugs", module = "jsr305")
            exclude(group = "org.jetbrains", module = "annotations")
            exclude(group = "com.ibm.icu", module = "icu4j")
            exclude(group = "it.unimi.dsi", module = "fastutil")
        }
        "additionalRuntimeClasspath"(api("icyllis.modernui:ModernUI-Core:${property("deps.modernui")}") {
            exclude(group = "org.slf4j", module = "slf4j-api")
            exclude(group = "org.apache.logging.log4j", module = "log4j-core")
            exclude(group = "org.apache.logging.log4j", module = "log4j-api")
            exclude(group = "com.google.code.findbugs", module = "jsr305")
            exclude(group = "org.jetbrains", module = "annotations")
            exclude(group = "com.ibm.icu", module = "icu4j")
            exclude(group = "it.unimi.dsi", module = "fastutil")
        })
        // Modern UI core extensions
        // Markdown (<=3.11.1) / Markflow (>=3.12.0) is required, others are optional
        compileOnly("icyllis.modernui:ModernUI-Markflow:${property("deps.modernui")}") {
            exclude(group = "org.slf4j", module = "slf4j-api")
            exclude(group = "org.apache.logging.log4j", module = "log4j-core")
            exclude(group = "org.apache.logging.log4j", module = "log4j-api")
            exclude(group = "com.google.code.findbugs", module = "jsr305")
            exclude(group = "org.jetbrains", module = "annotations")
            exclude(group = "com.ibm.icu", module = "icu4j")
            exclude(group = "it.unimi.dsi", module = "fastutil")
        }
        "additionalRuntimeClasspath"(api("icyllis.modernui:ModernUI-Markflow:${property("deps.modernui")}") {
            exclude(group = "org.slf4j", module = "slf4j-api")
            exclude(group = "org.apache.logging.log4j", module = "log4j-core")
            exclude(group = "org.apache.logging.log4j", module = "log4j-api")
            exclude(group = "com.google.code.findbugs", module = "jsr305")
            exclude(group = "org.jetbrains", module = "annotations")
            exclude(group = "com.ibm.icu", module = "icu4j")
            exclude(group = "it.unimi.dsi", module = "fastutil")
        })
    }
}

tasks {
    processResources {
        exclude("**/fabric.mod.json", "**/*.accesswidener", "**/neoforge.mods.toml")
    }

    named("createMinecraftArtifacts") {
        dependsOn("stonecutterGenerate")
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        from(jar.map { it.archiveFile })
        into(rootProject.layout.buildDirectory.file("libs/${project.property("mod.version")}"))
        dependsOn("build")
    }
}

java {
    withSourcesJar()
    val javaCompat = if (stonecutter.eval(stonecutter.current.version, ">=1.20.5")) {
        JavaVersion.VERSION_21
    } else {
        JavaVersion.VERSION_17
    }
    sourceCompatibility = javaCompat
    targetCompatibility = javaCompat
}
println(providers.environmentVariable("MAVEN_USERNAME").isPresent);
if (providers.environmentVariable("MAVEN_USERNAME").isPresent) publishing {
    publications {
        create<MavenPublication>("maven") {
            val current = LocalDateTime.now()
            /*val formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            val date = current.format(formatter)*/
            groupId = "org.infpancakefactory.ccb.tweaks"
            artifactId = base.archivesName.get()
            version = property("mod.version") as String + "+" + current.year + "." + current.month.value + "." + current.dayOfMonth + "+" + current.hour + "." + current.minute + "." + current.second + "+" + current.nano
        }
    }
    repositories {
        maven {
            url = uri("https://s.jerrya.top/repos/snapshots/")
            credentials {
                username = providers.environmentVariable("MAVEN_USERNAME").get()
                password = providers.environmentVariable("MAVEN_PWD").get()
            }
        }
    }
} else publishing {
    publications {
        create<MavenPublication>("maven") {
            val current = LocalDateTime.now()
            /*val formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            val date = current.format(formatter)*/
            groupId = "org.infpancakefactory.ccb.tweaks"
            artifactId = base.archivesName.get()
            version = property("mod.version") as String + "+" + current.year + "." + current.month.value + "." + current.dayOfMonth + "+" + current.hour + "." + current.minute + "." + current.second + "+" + current.nano
        }
    }
    repositories {
        maven {
            url = uri("https://s.jerrya.top/repos/snapshots/")
            credentials {
                username = env.MAVEN_USERNAME.orNull()
                password = env.MAVEN_PWD.orNull()
            }
        }
    }
}

val additionalVersionsStr = findProperty("publish.additionalVersions") as String?
val additionalVersions: List<String> = additionalVersionsStr
    ?.split(",")
    ?.map { it.trim() }
    ?.filter { it.isNotEmpty() }
    ?: emptyList()

publishMods {
    file = tasks.jar.map { it.archiveFile.get() }
    additionalFiles.from(tasks.named<org.gradle.jvm.tasks.Jar>("sourcesJar").map { it.archiveFile.get() })

    type = BETA
    displayName = "${property("mod.name")} ${property("mod.version")} for ${stonecutter.current.version} Forge"
    version = "${property("mod.version")}+${property("deps.minecraft")}-forge"
    changelog = /*provider { rootProject.file("CHANGELOG.md").readText() }*/""
    modLoaders.add("forge")

    modrinth {
        projectId = property("publish.modrinth") as String
        if (providers.environmentVariable("MODRINTH_TOKEN").isPresent)
            accessToken = providers.environmentVariable("MODRINTH_TOKEN")
        else accessToken = env.MODRINTH_API_KEY.orNull()
        minecraftVersions.add(stonecutter.current.version)
        minecraftVersions.addAll(additionalVersions)
        optional("modern-ui")
    }

    curseforge {
        projectId = property("publish.curseforge") as String
        if (providers.environmentVariable("CURSEFORGE_API_KEY").isPresent) {
            accessToken = providers.environmentVariable("CURSEFORGE_API_KEY")
        } else accessToken = env.CURSEFORGE_API_KEY.orNull()
        minecraftVersions.add(stonecutter.current.version)
        minecraftVersions.addAll(additionalVersions)
        optional("modern-ui")
    }
    /*github {
        repository = "0x724a/ccb"
        accessToken = env.GITHUB_API_KEY.orNull()
        commitish = "ccbtweaks/multi-dev"
    }*/
}