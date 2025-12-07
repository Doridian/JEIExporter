plugins {
    id("java")
    id("com.gradleup.shadow") version "8.3.7"
    id("maven-publish")
	id("net.minecraftforge.gradle") version "[6.0.24,6.2)"
}

group = "net.doridian"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

val minecraftVersion = "1.20.1"
val forgeVersion = "47.4.2"

repositories {
    mavenCentral()
    mavenLocal()

    maven {
        // this is the "fallback", but primary ends at 1.19.1, so, lol
        name = "ModMaven"
        url = uri("https://modmaven.dev")
    }

    maven {
        name = "Forge Maven"
        url = uri("https://maven.minecraftforge.net")
    }

    maven {
        name = "Parchment Maven"
        url = uri("https://maven.parchmentmc.org")
    }
}

dependencies {
    minecraft ("net.minecraftforge", "forge", "$minecraftVersion-$forgeVersion")
    compileOnly("mezz.jei:jei-1.20.1-forge:15.20.0.112")
    compileOnly("mezz.jei:jei-1.20.1-common:15.20.0.112")
    compileOnly("mezz.jei:jei-1.20.1-forge-api:15.20.0.112")
    compileOnly("mezz.jei:jei-1.20.1-common-api:15.20.0.112")
    compileOnly(files("JustEnoughResources-1.20.1-1.4.0.247.jar"))
}

minecraft {
    mappings( "official", minecraftVersion )
    reobf = true
}

tasks.shadowJar {
    // relocate("com.technicjelle.BMUtils", "${project.group}.${project.name}.BMUtils")
    // relocate("com.github.benmanes.caffeine", "${project.group}.${project.name}.caffeine")
    // relocate("org.checkerframework", "${project.group}.${project.name}.checkerframework")
    // relocate("com.google.errorprone", "${project.group}.${project.name}.errorprone")
    // relocate("org.intellij", "${project.group}.${project.name}.intellij")
    // relocate("org.jetbrains", "${project.group}.${project.name}.jetbrains")
    // archiveFileName = "${project.name}-${project.version}.jar"
}

tasks.build {
    dependsOn("shadowJar")
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        register("mavenJava", MavenPublication::class) {
            from(components["java"])
        }
    }
}
