import xyz.jpenilla.resourcefactory.bukkit.BukkitPluginYaml

plugins {
    id("java")
    id("xyz.jpenilla.resource-factory-bukkit-convention") version "1.3.1"
    id("com.gradleup.shadow") version "9.3.1"
}

dependencies {
    implementation(project(":MC_1_21_11"))
    implementation(project(":api"))

    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
}

java {
    toolchain {
        toolchain.languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.shadowJar {
    archiveClassifier.set("")
}

tasks.build {
    dependsOn(tasks.shadowJar)
}

bukkitPluginYaml {
    main = "me.raisy.nmsplugin.NMSPlugin"
    load = BukkitPluginYaml.PluginLoadOrder.STARTUP
    authors.add("Raisy")
    apiVersion = "1.21.10"
}