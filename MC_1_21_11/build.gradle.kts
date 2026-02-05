plugins {
    id("java")
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.19"
}

dependencies {
    paperweight.paperDevBundle("1.21.1-R0.1-SNAPSHOT")

    implementation(project(":api"))
}

java {
    toolchain {
        toolchain.languageVersion.set(JavaLanguageVersion.of(21))
    }
}