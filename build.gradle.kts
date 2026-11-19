import org.gradle.api.attributes.java.TargetJvmVersion
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import proguard.gradle.ProGuardTask

buildscript {
    repositories {
        mavenCentral()
    }
    dependencies {
        // 7.9.1+ reads Java 25 class files (the Paper 26.x API).
        classpath("com.guardsquare:proguard-gradle:7.10.0")
        classpath("org.jetbrains.kotlin:kotlin-metadata-jvm:2.4.20")
    }
    configurations.classpath {
        resolutionStrategy.force("org.jetbrains.kotlin:kotlin-metadata-jvm:2.4.20")
    }
}

plugins {
    kotlin("jvm") version "2.4.20"
    id("com.gradleup.shadow") version "9.6.1"
    // 3.x uses Paper's current downloads API; 2.3.1 used the retired v2 API.
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

group = "com.esmpfun"
version = "2.3.0"

// ============================================================================
// One jar for every supported Minecraft version (1.21 and newer):
//   ./gradlew build     build/libs/BetterAncientCities-<version>.jar
//
// Each subproject compiles against its own Paper API. common holds everything
// that is the same everywhere and is held to the oldest API, so nothing newer
// sneaks in. dialog holds the setup screens, which need 1.21.6 or newer; older
// servers get the chat tour. At startup ServerAdapters picks the adapter.
// ============================================================================
val paper121 = "1.21.1-R0.1-SNAPSHOT"
val paper1217 = "1.21.7-R0.1-SNAPSHOT"
val paper263 = "26.3.build.249-stable"
// TODO(26.4): no Paper 26.4 API is published yet. Point this at it once it is.
val paper264 = (findProperty("paper264Api") as String?) ?: paper263
// ./gradlew build -PcheckApi=<paper api> compiles common against another API, to see what breaks there.
val commonApi = (findProperty("checkApi") as String?) ?: paper121

val paperApi = mapOf(
    ":common" to commonApi,
    ":dialog" to paper1217,
    ":adapter-v26_4" to paper264,
)

allprojects {
    repositories {
        mavenCentral()
        maven("https://repo.papermc.io/repository/maven-public/") {
            name = "papermc-repo"
        }
        // Each extra repository may only serve its own packages, so nothing else can be swapped in.
        maven("https://jitpack.io") {
            name = "jitpack"
            content { includeGroup("com.github.ESMP-FUN.PluginPulse") }
        }
        maven("https://repo.faststats.dev/releases") {
            name = "faststatsReleases"
            content { includeGroupByRegex("dev\\.faststats.*") }
        }
    }

    apply(plugin = "org.jetbrains.kotlin.jvm")

    // JDK 25 compiles everything (Paper 26.x publishes Java 25 jars only, and Gradle 9
    // enforces the attribute); the output stays Java 21 so 1.21 servers can load it.
    configure<KotlinJvmProjectExtension> {
        jvmToolchain(25)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_21)
            freeCompilerArgs.add("-Xjdk-release=21")
        }
    }
    tasks.withType<JavaCompile>().configureEach { options.release.set(21) }
    configurations.matching { it.isCanBeResolved }.configureEach {
        attributes { attribute(TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE, 25) }
    }
}

subprojects {
    dependencies {
        "compileOnly"("io.papermc.paper:paper-api:${paperApi.getValue(path)}")
        if (path != ":common") "compileOnly"(project(":common"))
    }
}

project(":common") {
    dependencies {
        "implementation"(kotlin("stdlib"))
        "implementation"("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")

        // Database: SQLite by default, MySQL optional, both through HikariCP.
        "implementation"("org.xerial:sqlite-jdbc:3.53.4.0")
        // Paper ships slf4j, so HikariCP's copy is left out.
        "implementation"("com.zaxxer:HikariCP:7.1.0") {
            exclude(group = "org.slf4j", module = "slf4j-api")
        }
        // protobuf-java is only for the X DevAPI (jdbc:mysqlx), which is never used. Saves ~1.7 MB.
        "implementation"("com.mysql:mysql-connector-j:9.7.0") {
            exclude(group = "com.google.protobuf", module = "protobuf-java")
        }

        // PluginPulse: update checks and checksum-verified downloads.
        "implementation"("com.github.ESMP-FUN.PluginPulse:pluginpulse-core:v0.9.0")

        // Anonymous usage statistics, relocated below so other plugins' copies cannot clash.
        "implementation"("dev.faststats.metrics:bukkit:0.30.1")
    }
}

// Tests of the code sit in common (they reach its internal parts), tests of the bundled files in the root.
listOf(rootProject, project(":common")).forEach { p ->
    p.dependencies {
        "testImplementation"("org.junit.jupiter:junit-jupiter:6.1.3")
        "testRuntimeOnly"("org.junit.platform:junit-platform-launcher")
        "testImplementation"("io.mockk:mockk:1.14.11")
        "testImplementation"("io.papermc.paper:paper-api:$paper121")
    }
    p.tasks.withType<Test>().configureEach {
        useJUnitPlatform()
        // MockK attaches an agent to the test JVM, which JDK 24 and newer refuse unless asked.
        jvmArgs("-XX:+EnableDynamicAgentLoading", "-Djdk.attach.allowAttachSelf=true")
    }
}

// ProGuard rebuilds every stack frame from the classes it is given as libraries, reading
// each class from the first jar that has it. The oldest API comes first, so a frame in the
// shared code can never name a type only newer servers have; newer jars fill in the rest.
val proguardApiOldest: Configuration = configurations.create("proguardApiOldest")
val proguardApiNewer: Configuration = configurations.create("proguardApiNewer") { isTransitive = false }

dependencies {
    implementation(project(":common"))
    implementation(project(":adapter-v26_4"))
    implementation(project(":dialog"))

    proguardApiOldest("io.papermc.paper:paper-api:$paper121")
    proguardApiNewer("io.papermc.paper:paper-api:$paper1217")
    proguardApiNewer("io.papermc.paper:paper-api:$paper263")
}

tasks.processResources {
    val props = mapOf("version" to version)
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("plugin.yml") { expand(props) }
}

tasks.jar { enabled = false }

// The full jar before shrinking; only an input for proguardJar.
tasks.shadowJar {
    archiveClassifier.set("full")
    destinationDirectory.set(layout.buildDirectory.dir("shadow"))
    from("SOURCE-AVAILABLE.txt")

    // Kotlin, coroutines, org.sqlite and com.mysql stay where they are: the JDBC
    // drivers are loaded by class name and ServiceLoader.
    relocate("com.zaxxer.hikari", "io.github.darkstarworks.acp.hikari")
    relocate("io.github.darkstarworks.pluginpulse", "io.github.darkstarworks.acp.pluginpulse")
    relocate("dev.faststats", "io.github.darkstarworks.acp.faststats")

    // Paper refuses a jar with duplicate entries. Both drivers register in
    // META-INF/services/java.sql.Driver, so the files are merged. Shadow only merges
    // duplicates it is allowed to see, hence INCLUDE here; the merge still writes one
    // entry. Without it the MySQL driver silently drops out of the jar.
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
    mergeServiceFiles()
    // Each FastStats module ships the same faststats.properties; keep one. Scoped to
    // this path, because a task-wide strategy would override mergeServiceFiles().
    filesMatching("META-INF/faststats.properties") {
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    }

    // The X DevAPI (jdbc:mysqlx) is never used; only classic jdbc:mysql connections are.
    exclude("com/mysql/cj/x/**")
    exclude("com/mysql/cj/xdevapi/**")
    exclude("META-INF/maven/**", "META-INF/versions/**", "module-info.class")

    // The MySQL connector is signed; its signature files must go or the jar will not load.
    exclude("META-INF/*.SF")
    exclude("META-INF/*.DSA")
    exclude("META-INF/*.RSA")

    // sqlite-jdbc pulls in slf4j-api too; Paper already has it.
    exclude("org/slf4j/**")

    // Keep only the SQLite natives servers run on: Linux x86_64, Linux aarch64 and
    // Windows x86_64. An allow-list, so platforms added by a newer driver stay out.
    // A host on anything else fails to start with "No native library".
    val keptNatives = listOf("Linux/x86_64/", "Linux/aarch64/", "Windows/x86_64/")
    exclude { e ->
        e.path.startsWith("org/sqlite/native/") && !e.isDirectory &&
            keptNatives.none { e.path.startsWith("org/sqlite/native/$it") }
    }
}

val shippedJar = layout.buildDirectory.file("libs/${rootProject.name}-$version.jar")

val proguardJar = tasks.register<ProGuardTask>("proguardJar") {
    dependsOn(tasks.shadowJar)
    injars(tasks.shadowJar.flatMap { it.archiveFile })
    outjars(shippedJar)
    configuration("proguard-rules.pro")

    // JDK 21's modules: the oldest Java the jar runs on, and JDK 25 ships without jmods.
    val jmods = javaToolchains.launcherFor { languageVersion.set(JavaLanguageVersion.of(21)) }
        .map { it.metadata.installationPath.dir("jmods") }
    listOf("java.base", "java.logging", "java.sql", "java.naming", "java.management", "java.net.http",
        "java.security.jgss", "java.security.sasl", "java.transaction.xa", "jdk.unsupported")
        .forEach { m -> libraryjars(jmods.map { it.file("$m.jmod") }) }
    libraryjars(proguardApiOldest)
    libraryjars(proguardApiNewer)
}

tasks.assemble { dependsOn(proguardJar) }
tasks.build { dependsOn(proguardJar) }

runPaper {
    disablePluginJarDetection()
}

tasks.runServer {
    dependsOn(proguardJar)
    // ./gradlew runServer -PrunMc=26.3 boots the same jar on another version.
    val mc = (findProperty("runMc") as String?) ?: "1.21.1"
    minecraftVersion(mc)
    // 1.21 servers run on Java 21, 26.x on Java 25.
    javaLauncher.set(javaToolchains.launcherFor {
        languageVersion.set(JavaLanguageVersion.of(if (mc.startsWith("1.")) 21 else 25))
    })
    pluginJars(shippedJar)
    // Runs in the shared test server for this version, see ../test-servers/README.md.
    runDirectory.set(file("../test-servers/paper-$mc"))
    jvmArgs("-DbundlerRepoDir=${file("../test-servers/shared").path}", "-Xms256M", "-Xmx1G")
}
