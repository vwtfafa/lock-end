plugins {
    id("lockend.java-conventions")
    // ModDevGradle version must be a constant expression (Gradle restriction);
    // verified against the plugin portal metadata before use.
    id("net.neoforged.moddev") version "2.0.151"
    id("com.gradleup.shadow") version "9.6.1"
}

// The NeoForge version itself comes from gradle.properties (verified against
// maven.neoforged.net before bumping).
val neoForgeVersion = providers.gradleProperty("neoForgeVersion").get()
val fastStatsVersion = providers.gradleProperty("fastStatsVersion").get()
val fastStatsMinecraftVersion = providers.gradleProperty("fastStatsMinecraftVersion").get()

repositories {
    mavenCentral()
    maven {
        url = uri("https://repo.faststats.dev/releases")
    }
}

val sharedModules by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
}

dependencies {
    implementation(project(":lock-end-api"))
    implementation(project(":lock-end-core"))
    // FastStats is bundled via JarJar: the 0.33.1+mc26.4 NeoForge SDK
    // declares minecraft [26.4,26.5), which covers 26.4.1, so FML accepts the
    // nested mod at startup. The adapter still probes for the SDK by name.
    implementation("dev.faststats.metrics:neoforge:$fastStatsVersion+mc$fastStatsMinecraftVersion")
    jarJar("dev.faststats.metrics:neoforge:$fastStatsVersion+mc$fastStatsMinecraftVersion")
    sharedModules(project(":lock-end-api"))
    sharedModules(project(":lock-end-core"))

    testImplementation("com.google.code.gson:gson:2.15.0")
}

neoForge {
    // Enables modding on the main source set and pulls the NeoForge/Minecraft
    // toolchain artifacts (ModDevGradle resolves maven.neoforged.net itself).
    version = neoForgeVersion

    runs {
        create("server") {
            server()
        }
    }

    mods {
        create("lockend") {
            sourceSet(sourceSets.main.get())
        }
    }
}

tasks {
    shadowJar {
        archiveBaseName.set("lock-end-neoforge")
        archiveVersion.set(project.version.toString())
        archiveClassifier.set("")

        dependsOn("jar")
        configurations = listOf(sharedModules)
        // Minecraft / NeoForge already ship SLF4J and Gson on the app
        // classloader. Bundling a second copy into the mod jar causes
        // LinkageError / ClassCastException (TRANSFORMER vs app).
        exclude("org/slf4j/**")
        exclude("META-INF/maven/org.slf4j/**")
        exclude("com/google/gson/**")
        exclude("META-INF/maven/com.google.code.gson/**")
        from({
            zipTree(project.tasks.named("jar").get().outputs.files.singleFile)
        }) {
            include("META-INF/jarjar/**")
        }
    }

    // ModDevGradle registers no remapping tasks (NeoForge uses the official
    // Mojang names), so the plain jar becomes the dev artifact and the shadow
    // jar is the distributable mod.
    jar {
        archiveClassifier.set("dev")
    }
}

tasks.processResources {
    val props = mapOf("version" to project.version)
    inputs.properties(props)
    filteringCharset = "UTF-8"

    // Ship the mod version into neoforge.mods.toml like the other modules do.
    filesMatching("META-INF/neoforge.mods.toml") {
        expand(props)
    }

    from(rootProject.file("THIRD-PARTY-NOTICES.md")) {
        into("META-INF")
    }
}
