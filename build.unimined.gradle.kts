//@file:Suppress("UnstableApiUsage")
//
//
//
//plugins {
//    id("xyz.wagyourtail.unimined") version "1.0.0-SNAPSHOT" apply true
//    id ("dev.architectury.loom") version "1.3-SNAPSHOT"
//    id ("maven-publish")
//    id("dev.kikugie.postprocess.jsonlang")
//    id("me.modmuss50.mod-publish-plugin")
//}
//
//tasks.named<ProcessResources>("processResources") {
//    fun prop(name: String) = project.property(name) as String
//
//    val props = HashMap<String, String>().apply {
//        this["version"] = prop("mod.version")
//        this["minecraft"] = prop("deps.minecraft")
//    }
//
//    filesMatching(listOf("fabric.mod.json", "META-INF/neoforge.mods.toml", "META-INF/mods.toml")) {
//        expand(props)
//    }
//}
//
//version = "${property("mod.version")}+${property("deps.minecraft")}-fabric"
//base.archivesName = property("mod.id") as String
//
//loom {
//
//    // use this if you are using the official mojang mappings
//    // and want loom to stop warning you about their license
//    silentMojangMappingsLicense()
//
//    // since loom 0.10, you are **required** to use the
//    // "forge" block to configure forge-specific features,
//    // such as the mixinConfigs array or datagen
//    forge {
//        // specify the mixin configs used in this mod
//        // this will be added to the jar manifest as well!
//        mixinConfigs(
//            "examplemod.mixins.json"
//        )
//
//        // missing access transformers?
//        // don't worry, you can still use them!
//        // note that your AT *MUST* be located at
//        // src/main/resources/META-INF/accesstransformer.cfg
//        // to work as there is currently no config option to change this.
//        // also, any names used in your access transformer will need to be
//        // in SRG mapped ("func_" / "field_" with MCP class names) to work!
//        // (both of these things may be subject to change in the future)
//    }
//}
//
//jsonlang {
//    languageDirectories = listOf("assets/${property("mod.id")}/lang")
//    prettyPrint = true
//}
//
//repositories {
//    mavenLocal()
//}
//
//
//dependencies {
//    // to change the versions see the gradle.properties file
//    minecraft ( "com.mojang:minecraft:${property("deps.minecraft")}")
//
//    // choose what mappings you want to use here
//    // leave this uncommented if you want to use
//    // mojang's official mappings, or feel free
//    // to add your own mappings here (how about
//    // mojmap layered with parchment, for example?)
//    mappings (loom.officialMojangMappings())
//
//    // uncomment this if you want to use yarn mappings
//    // mappings "net.fabricmc:yarn:${project.yarn_mappings}:v2"
//
//    // your forge dependency, this is **required** when using Forge Loom in forge mode!
//    "forge"("net.minecraftforge:forge:${property("deps.minecraft")}-${property("deps.forge")}")
//
//    // additional dependencies can be specified using loom's regular format
//    // specifying a "mod" dependency (like modImplementation or modApi)
//    // will cause loom to remap the file to your specified mappings
//
//    // in this example, we'll be adding JEI as a dependency
//    // according to their developer example on GitHub
//    // see: https://github.com/mezz/JustEnoughItems/wiki/Getting-Started
//    // compile against the JEI API but do not include it at runtime
//    // don't worry about loom "not finding a forge mod" here,
//    // JEI's api just doesn't have any class with an @Mod annotation
//    // modCompileOnly "mezz.jei:jei-1.16.5:${jei_version}:api"
//    // at runtime, use the full JEI jar
//    // modRuntimeOnly "mezz.jei:jei-1.16.5:${jei_version}"
//}
//
//tasks {
//    processResources {
//        exclude("**/neoforge.mods.toml", "**/fabric.mods.json")
//    }
//
//    register<Copy>("buildAndCollect") {
//        group = "build"
//        from(remapJar.map { it.archiveFile })
//        into(rootProject.layout.buildDirectory.file("libs/${project.property("mod.version")}"))
//        dependsOn("build")
//    }
//}
//
//java {
//    withSourcesJar()
//    val javaCompat = if (stonecutter.eval(stonecutter.current.version, ">=1.21")) {
//        JavaVersion.VERSION_21
//    } else {
//        JavaVersion.VERSION_17
//    }
//    sourceCompatibility = javaCompat
//    targetCompatibility = javaCompat
//}
//
//val additionalVersionsStr = findProperty("publish.additionalVersions") as String?
//val additionalVersions: List<String> = additionalVersionsStr
//    ?.split(",")
//    ?.map { it.trim() }
//    ?.filter { it.isNotEmpty() }
//    ?: emptyList()
//
//publishMods {
//    file = tasks.remapJar.map { it.archiveFile.get() }
//    additionalFiles.from(tasks.remapSourcesJar.map { it.archiveFile.get() })
//
//    type = BETA
//    displayName = "${property("mod.name")} ${property("mod.version")} for ${stonecutter.current.version} Fabric"
//    version = "${property("mod.version")}+${property("deps.minecraft")}-fabric"
//    changelog = provider { rootProject.file("CHANGELOG.md").readText() }
//    modLoaders.add("fabric")
//
//    modrinth {
//        projectId = property("publish.modrinth") as String
//        accessToken = env.MODRINTH_API_KEY.orNull()
//        minecraftVersions.add(stonecutter.current.version)
//        minecraftVersions.addAll(additionalVersions)
//        requires("fabric-api")
//    }
//
//    curseforge {
//        projectId = property("publish.curseforge") as String
//        accessToken = env.CURSEFORGE_API_KEY.orNull()
//        minecraftVersions.add(stonecutter.current.version)
//        minecraftVersions.addAll(additionalVersions)
//        requires("fabric-api")
//    }
//}