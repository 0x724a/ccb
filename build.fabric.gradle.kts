@file:Suppress("UnstableApiUsage")

import net.darkhax.curseforgegradle.TaskPublishCurseForge
import org.gradle.internal.impldep.com.google.api.client.util.Data.mapOf
import org.gradle.kotlin.dsl.register
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


plugins {
    id("fabric-loom")
    id("dev.kikugie.postprocess.jsonlang")
    id("me.modmuss50.mod-publish-plugin")
    id("dev.kikugie.fletching-table.fabric")
    id("maven-publish")
    id ("net.darkhax.curseforgegradle")
    id("com.modrinth.minotaur")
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

fletchingTable {
    accessConverter.register(sourceSets["main"]) {
        // Access widener file relative to `src/main/resources`

    }
    j52j.register("main") {
        extension("json", "assets/**/*.json5")
        extension("mcmeta", "pack.json5")
    }
}

var loaderName = "fabric"

val localTimeNow: LocalDateTime? = LocalDateTime.now()
/*val formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
val date = current.format(formatter)*/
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
base.archivesName = property("mod.id") as String

println("Is Release Stat: " + providers.environmentVariable("RELEASE_STAT").getOrElse("UNSTABLE"));
println("Is Stable: $isStable")

loom {
    accessWidenerPath =
        rootProject.file("src/main/resources/${sc.current.version}-${property("mod.id")}.accesswidener")
    runs {
        create("clientLogin") {
            client()
            ideConfigGenerated(true)
            programArgs("--launch_target", "net.fabricmc.loader.impl.launch.knot.KnotClient")
            mainClass.set("net.covers1624.devlogin.DevLogin")
        }
        named("client") {
            ideConfigGenerated(true)
            programArgs("--launch_target", "net.fabricmc.loader.impl.launch.knot.KnotClient")
            mainClass.set("net.covers1624.devlogin.DevLogin")
        }
    }
}

jsonlang {
    languageDirectories = listOf("assets/${property("mod.id")}/lang")
    prettyPrint = true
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
    localRuntime("net.covers1624:DevLogin:0.1.0.5")

    annotationProcessor("com.github.bawnorton.mixinsquared:mixinsquared-fabric:${property("deps.mixinsquared")}")
        ?.let { implementation(it) }
        ?.let { include(it) }
    modImplementation ("me.fallenbreath:conditional-mixin-fabric:0.6.4")
    include ("me.fallenbreath:conditional-mixin-fabric:0.6.4")

    if (hasProperty("deps.forgeconfigapiport")) {
        if (sc.eval(sc.current.version, ">=1.16 < 1.19.3")) {
            modImplementation("net.minecraftforge:forgeconfigapiport-fabric:${property("deps.forgeconfigapiport")}")
            implementation("com.electronwill.night-config:core:3.6.3")?.let { include(it) }
            implementation("com.electronwill.night-config:toml:3.6.3")?.let { include(it) }
        } else {
            modApi("fuzs.forgeconfigapiport:forgeconfigapiport-fabric:${property("deps.forgeconfigapiport")}")
            if (sc.eval (sc.current.version, ">=1.20.2"))
                modApi("fuzs.forgeconfigapiport:forgeconfigapiport-common-neoforgeapi:${property("deps.forgeconfigapiport")}")
            if (sc.eval (sc.current.version, ">=1.19.3 <1.20.2"))
                modApi("fuzs.forgeconfigapiport:forgeconfigapiport-common:${property("deps.forgeconfigapiport")}")
        }

    }

    if (hasProperty("deps.modernui") && sc.eval(sc.current.version, ">=1.20")){
        // If you are on Fabric, uncomment this and find a compatible FCAPI version.
        // modApi "fuzs.forgeconfigapiport:forgeconfigapiport-fabric:${fcapi_version}"
        implementation("icyllis.modernui:ModernUI-Core:${property("deps.modernui")}")
        // Modern UI core extensions
        // Markdown (<=3.11.1) / Markflow (>=3.12.0) is required, others are optional
        if (sc.eval(sc.current.version, "!=1.21.3"))
            implementation("icyllis.modernui:ModernUI-Markflow:${property("deps.modernui")}")
        else
            implementation("icyllis.modernui:ModernUI-Markdown:${property("deps.modernui")}")
        // Choose one of Fabric or NeoForge
        modImplementation("icyllis.modernui:ModernUI-Fabric:${property("deps.minecraft")}-${property("deps.modernuimc")}")
    }

    if (hasProperty("deps.modmenu"))
        modImplementation("com.terraformersmc:modmenu:${property("deps.modmenu")}")

    minecraft("com.mojang:minecraft:${property("deps.minecraft")}")
    mappings(loom.layered {
        officialMojangMappings()
        if (hasProperty("deps.parchment"))
            parchment("org.parchmentmc.data:parchment-${property("deps.parchment")}@zip")
    })
    modImplementation("net.fabricmc:fabric-loader:${property("deps.fabric-loader")}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric-api")}")
    val modules: List<String>
    if (sc.eval(sc.current.version, ">1.18"))
        modules = listOf("transitive-access-wideners-v1", "registry-sync-v0", "resource-loader-v0")
    else
        modules = listOf("registry-sync-v0", "resource-loader-v0")
    for (it in modules)
        modImplementation(fabricApi.module(
            "fabric-$it",
            property("deps.fabric-api") as String
        ))
}

fabricApi {
    configureDataGeneration() {
        outputDirectory = file("$rootDir/src/main/generated")
        client = true
    }
}

tasks {
    processResources {
        exclude("**/neoforge.mods.toml", "**/mods.toml")
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        from(remapJar.map { it.archiveFile })
        into(rootProject.layout.buildDirectory.file("libs/${project.property("mod.version")}"))
        dependsOn("build")
    }

    named("processResources").configure { dependsOn("stonecutterGenerate") }
}

java {
    withSourcesJar()
    val javaCompat = if (stonecutter.eval(stonecutter.current.version, ">=1.20.5 <26.1")) {
        JavaVersion.VERSION_21
    } else if (sc.eval(sc.current.version, ">=26.1")) {
        JavaVersion.VERSION_25
    } else {
        JavaVersion.VERSION_17
    }
    sourceCompatibility = javaCompat
    targetCompatibility = javaCompat

    manifest {
        attributes(
            if (providers.environmentVariable("RELEASE_STAT").isPresent)
                Pair("ReleaseStat", providers.environmentVariable("RELEASE_STAT").get())
            else
                Pair("ReleaseStat" , env.RELEASE_STAT.orElse(""))
        )
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = property("mod.group") as String
            artifactId = base.archivesName.get() + "-" + loaderName + "-MC" + property("deps.minecraft")
            var releaseStat: String = if (providers.environmentVariable("RELEASE_STAT").isPresent)
                providers.environmentVariable("RELEASE_STAT").get()
            else
                env.RELEASE_STAT.orElse("")
            if (releaseStat.equals("STABLE"))
                version =
                    project.version as String?
            else if (localTimeNow != null) {
                version =
                    property("mod.version") as String + "+" + property("deps.minecraft") as String + "-" + loaderName + "+" + localTimeNow.year + "." + localTimeNow.month.value + "." + localTimeNow.dayOfMonth + "+" + localTimeNow.hour + "." + localTimeNow.minute + "." + localTimeNow.second + "+" + localTimeNow.nano
            }
            else version =
                project.version as String? + "UNSTABLE"
            from(components["java"])
        }
    }
    repositories {
        maven {
            if (isStable)
                url = uri("https://repos.jerrya.top/releases/")
            else url = uri("https://repos.jerrya.top/snapshots/")

            credentials {
                if (providers.environmentVariable("MAVEN_USERNAME").isPresent)
                    username = providers.environmentVariable("MAVEN_USERNAME").get()
                else username = env.MAVEN_USERNAME.orNull()
                if (providers.environmentVariable("MAVEN_PWD").isPresent)
                    password = providers.environmentVariable("MAVEN_PWD").get()
                else password = env.MAVEN_PWD.orNull()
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
    file = tasks.remapJar.map { it.archiveFile.get() }
    additionalFiles.from(tasks.remapSourcesJar.map { it.archiveFile.get() })

    type = BETA
    displayName = "${property("mod.name")} ${property("mod.version")} for ${stonecutter.current.version} Fabric"
    version = "${property("mod.version")}+${property("deps.minecraft")}-fabric"
    changelog = /*provider { rootProject.file("CHANGELOG.md").readText() }*/""
    modLoaders.add("fabric")

    github {
        repository = "0x724a/ccb"
        if (providers.environmentVariable("GITHUB_API_TOKEN").isPresent) {
            accessToken = providers.environmentVariable("GITHUB_API_TOKEN")
        } else accessToken = env.GITHUB_API_TOKEN.orNull()
        commitish = "ccbtweaks/multi-dev"
    }

    curseforge {
        projectId = property("publish.curseforge") as String
        if (providers.environmentVariable("CURSEFORGE_API_KEY").isPresent) {
            accessToken = providers.environmentVariable("CURSEFORGE_API_KEY")
        } else accessToken = env.CURSEFORGE_API_KEY.orNull()
        minecraftVersions.add(stonecutter.current.version)
        minecraftVersions.addAll(additionalVersions)
        if (sc.eval(sc.current.version, ">=1.20 <1.21.5"))
            optional("modern-ui")
    }

}


modrinth {
    println("sc:" + sc.current.version + "mc:" + property("deps.minecraft") as String + additionalVersions + "modrinth now.")

    projectId.set(property("publish.modrinth") as String)
    file = tasks.jar.map { it.archiveFile.get() }

    additionalFiles.add(tasks.named("sourcesJar"))

    if (providers.environmentVariable("MODRINTH_TOKEN").isPresent)
        token = providers.environmentVariable("MODRINTH_TOKEN")
    else token = env.MODRINTH_API_KEY.orNull()

    versionType.set("beta")
    versionName.set("${property("mod.name")} ${property("mod.version")} for ${stonecutter.current.version} NeoForge")
    versionNumber.set("${property("mod.version")}+${property("deps.minecraft")}-" + "fab")

    if (sc.eval(sc.current.version, "1.21.1"))
        changelog = provider { rootProject.file("CHANGELOG.md").readText() }
    else changelog = ""

    loaders.add(loaderName)


    uploadFile.set(tasks.remapJar)

    additionalFiles.add(tasks.named("remapSourcesJar"))

    gameVersions.add(property("deps.minecraft") as String)
    gameVersions.addAll(additionalVersions)

    dependencies {
        if (sc.eval(sc.current.version, "!=1.21.5 <1.21.11"))
            optional.project("modern-ui")
    }
}

tasks.register<TaskPublishCurseForge>("curseforge") {

    group = "publishing"
    var mainFile = upload(project.property("publish.curseforge"), tasks.remapJar)

    if (providers.environmentVariable("CURSEFORGE_API_KEY").isPresent) {
        apiToken = providers.environmentVariable("CURSEFORGE_API_KEY")
    } else apiToken = env.CURSEFORGE_API_KEY.orNull()


    var verList = ArrayList<String>();

    verList.add(stonecutter.current.version)

    additionalVersions.forEach {
        v -> run {
            verList.add(v)
        }
    }

    verList.forEach { v -> mainFile.addGameVersion(v) }


    mainFile.releaseType = "beta"
    mainFile.changelogType = "markdown"
    //mainFile.addIncompatibility("")
    mainFile.addOptional("modern-ui")

    mainFile.displayName = "${project.property("mod.name")} ${project.property("mod.version")} for ${stonecutter.current.version} NeoForge"
    version = "${project.property("mod.version")}+${project.property("deps.minecraft")}-" + loaderName
    if (sc.eval(sc.current.version, "1.21.1"))
        mainFile.changelog = provider { rootProject.file("CHANGELOG.md").readText() }
    else mainFile.changelog = ""

    mainFile.addModLoader(loaderName)

    // The sources JAR
    var sourcesFile = mainFile.withAdditionalFile(tasks.named("remapSourcesJar"))
    //sourcesFile.changelog = file('changelog.md')

    // The JavaDoc JAR
    /*var javadocFile = mainFile.withAdditionalFile(javadocJar)
    javadocFile.changelog = 'This is a test JavaDoc file!'
    javadocFile.displayName = "JavaDoc - ${version}"*/
}
