rootProject.name = "JEIExporter"

pluginManagement {
    repositories {
        mavenCentral()
        mavenLocal()

        maven {
            name = "Forge Maven"
            url = uri("https://maven.minecraftforge.net")
        }

        maven {
            name = "Parchment Maven"
            url = uri("https://maven.parchmentmc.org")
        }
    }
}
