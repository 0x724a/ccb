plugins {
    id("dev.kikugie.stonecutter") version "0.8"/*"0.8-alpha.12"*/
    id("dev.kikugie.fletching-table") version "+" apply false
    id("co.uzzu.dotenv.gradle") version "+"/*"4.0.0"*/
    id("fabric-loom") version "1.14-SNAPSHOT" apply false
    id("net.neoforged.moddev") version "+"/*"2.0.133"*/ apply false
    id("net.neoforged.moddev.legacyforge") version "+"/*"2.0.133"*/ apply false
    id ("dev.kikugie.postprocess.jsonlang") version "+"/* "2.1-beta.4"*/ apply false
    id("me.modmuss50.mod-publish-plugin") version "+"/*"1.1.+"*/ apply false
    //id("xyz.wagyourtail.unimined") version "1.0.0-SNAPSHOT" apply false
    //id("org.spongepowered.mixin") version "0.7.38" apply false
    //id ("dev.architectury.loom") version "1.3-SNAPSHOT" apply false
}

stonecutter active "1.21.1+neoforge"

stonecutter parameters {
    constants.match(node.metadata.project.substringAfterLast('+'), "fabric", "neoforge", "legacyforge")
    filters.include("**/*.fsh", "**/*.vsh")
}

stonecutter tasks {
    order("publishModrinth")
    order("publishCurseforge")
}

for (version in stonecutter.versions.map { it.version }.distinct()) tasks.register("publish$version") {
    group = "publishing"
    dependsOn(stonecutter.tasks.named("publishMods") { metadata.version == version })
}


