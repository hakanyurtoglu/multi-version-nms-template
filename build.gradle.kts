plugins {
    id("java")
}

group = "me.raisy.nmsplugin"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

allprojects {
    group = "me.raisy.nmsplugin"
    version = "1.1.1"

    repositories {
        mavenCentral()
        maven {
            url = uri("https://repo.papermc.io/repository/maven-public/")
        }
    }
}

java {
    toolchain {
        toolchain.languageVersion.set(JavaLanguageVersion.of(21))
    }
}
