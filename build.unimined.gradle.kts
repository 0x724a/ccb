@file:Suppress("UnstableApiUsage")

import java.time.LocalDateTime


plugins {
    id("xyz.wagyourtail.unimined") version "1.4.2-SNAPSHOT"
    id("maven-publish")
    id("me.modmuss50.mod-publish-plugin")
    id ("dev.kikugie.postprocess.jsonlang")
    id("dev.kikugie.fletching-table")
    id ("net.darkhax.curseforgegradle")
    id("com.modrinth.minotaur")
    id("com.gradleup.shadow") version "9.4.0"
}

tasks.named<ProcessResources>("processResources") {
    fun prop(name: String) = project.property(name) as String

    val props = HashMap<String, String>().apply {
        this["version"] = prop("mod.version")
        this["minecraft"] = prop("deps.minecraft")
        this["modgroup"] = prop("mod.group")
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

    filesMatching(listOf(
        "fabric.mod.json",
        "META-INF/neoforge.mods.toml",
        "META-INF/mods.toml"
    )) {
        expand(props)
    }
}

var loaderName = "forge"

val localTimeNow: LocalDateTime? = LocalDateTime.now()

var isStable = false;
if (providers.environmentVariable("RELEASE_STAT").isPresent)
    isStable = providers.environmentVariable("RELEASE_STAT").get().equals("STABLE")
else isStable = env.RELEASE_STAT.orElse("UNSTABLE").equals("STABLE")

if (isStable)
    version = "${property("mod.version")}+${property("deps.minecraft")}-" + loaderName
else if (localTimeNow != null)
    version = "${property("mod.version")}+${property("deps.minecraft")}-" + loaderName + "+" + localTimeNow.year + "." + localTimeNow.month.value + "." + localTimeNow.dayOfMonth + "+" + localTimeNow.hour + "." + localTimeNow.minute + "." + localTimeNow.second + "+" + localTimeNow.nano
else version = "${property("mod.version")}+${property("deps.minecraft")}-" + loaderName + "+UNSTABLE"

base.archivesName = property("mod.id") as String

println("Is Release Stat: " + providers.environmentVariable("RELEASE_STAT").getOrElse("UNSTABLE"));
println("Is Stable: $isStable")

jsonlang {
    languageDirectories = listOf("assets/${property("mod.id")}/lang")
    prettyPrint = true
}
val modCompileOnly by configurations.creating
/*val modImplementation by configurations.creating*/
configurations {
    compileOnly {
        extendsFrom(modCompileOnly)
    }
/*    implementation {
        extendsFrom(modImplementation)
    }*/
}

unimined.minecraft(sourceSets["main"]) {
    version("${property("deps.minecraft")}")

    minecraftForge() {
        loader("${property("deps.forge")}")
        accessTransformer("../../src/main/resources/META-INF/${sc.current.version}-accesstransformer.cfg")
    }

    defaultRemapJar = true

    mods {
        remap(modCompileOnly) {}/*
        remap(modImplementation) {}*/

        modImplementation {
            //catchAWNamespaceAssertion()
        }
    }

    runs {
        config("client") {
            javaVersion = JavaVersion.VERSION_1_8 // change the java version
            //args.add("--my-arg") // add an argument to the runClient task
        }
    }

    mappings {
        mojmap()
        val (mc, ver) = (property("deps.parchment") as String).split(':')
        parchment(mc, ver, true)
        devNamespace("mojmap")
        searge()
    }
}
java {
    withSourcesJar()
    val javaCompat = JavaVersion.VERSION_1_8
    sourceCompatibility = javaCompat
    targetCompatibility = javaCompat
}

repositories {
    mavenCentral()
    maven(url = "https://maven.parchmentmc.org") {
        name = "ParchmentMC"
    }
    mavenLocal()
    //maven(url = "https://raw.githubusercontent.com/Fuzss/modresources/main/maven/") {
    maven(url = "https://gh.fhjhy.top/https://raw.github.com/Fuzss/modresources/main/maven/") {
        name = "Fuzs Mod Resources"
    }
    maven { setUrl("https://maven.parchmentmc.org") }
    maven("https://cursemaven.com/") {
        name = "Curse Maven"
    }
    maven("https://maven.terraformersmc.com/") {
        name = "Terraformers"
    }
    maven(url = "https://maven.izzel.io/releases/") {
        name = "IzzelAliz Maven"
    }
    maven { url = uri("https://maven.bawnorton.com/releases") }

    // Mirror
    maven { url = uri("https://maven.enjarai.dev/mirrors") }

    maven { url = uri("https://jitpack.io") }

    maven { url = uri("https://maven.fallenbreath.me/releases") }
    maven("https://maven.covers1624.net/")
}
dependencies {
/*
    annotationProcessor("com.github.bawnorton.mixinsquared:mixinsquared-common:${property("deps.mixinsquared")}")?.let { compileOnly(it) }
    jarJar("com.github.bawnorton.mixinsquared:mixinsquared-forge:${property("deps.mixinsquared")}")
    modImplementation("com.github.bawnorton.mixinsquared:mixinsquared-forge:${property("deps.mixinsquared")}")

    annotationProcessor ("org.spongepowered:mixin:0.8.5:processor")
    implementation("io.github.llamalad7:mixinextras-neoforge:0.5.2")

    include("io.github.llamalad7:mixinextras-neoforge:0.5.2")
    include("me.fallenbreath:conditional-mixin-forge:0.6.4")
    modImplementation("io.github.llamalad7:mixinextras-neoforge:0.5.2")
    modImplementation("me.fallenbreath:conditional-mixin-forge:0.6.4")
*/

}