import com.diffplug.spotless.LineEnding
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.KotlinJvm
import com.vanniktech.maven.publish.SourcesJar
import org.gradle.api.attributes.java.TargetJvmVersion
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `java-library`
    // The Kotlin version is also the kotlin-stdlib version the published POM declares. It must not
    // be lower than the stdlib any dependency asks for (kotlinx-serialization-json 1.12.0 asks for
    // 2.4.10): Gradle would still build and test against the higher one, but a Maven consumer takes
    // the POM's direct version and gets the lower.
    kotlin("jvm") version "2.4.10"
    kotlin("plugin.serialization") version "2.4.10"
    id("org.jetbrains.dokka") version "2.2.0"
    id("org.jetbrains.dokka-javadoc") version "2.2.0"
    id("com.vanniktech.maven.publish") version "0.36.0"
    id("com.diffplug.spotless") version "8.11.0"
}

group = providers.gradleProperty("GROUP").get()

version = providers.gradleProperty("VERSION_NAME").get()

repositories {
    mavenCentral()
}

dependencies {
    api("com.squareup.okhttp3:okhttp:5.3.2")
    api("org.jetbrains.kotlinx:kotlinx-serialization-json:1.12.0")
    compileOnly("org.jetbrains:annotations:26.0.2")

    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testImplementation("com.squareup.okhttp3:mockwebserver3:5.3.2")
    testImplementation("org.junit-pioneer:junit-pioneer:2.3.0")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    jvmToolchain(21)

    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_1_8)
        freeCompilerArgs.add("-Xjdk-release=1.8")
        allWarningsAsErrors.set(true)
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

// One layout for every source file, 100 columns and 4-space indents on both sides: ktfmt's
// kotlinlang style for Kotlin, google-java-format's AOSP style for Java. spotlessApply formats;
// spotlessCheck runs as part of check. google-java-format runs inside Gradle's JVM, and 1.28.0 is
// its last version that runs on JDK 17.
spotless {
    // Line endings are left to .gitattributes (text=auto stores LF), since a checkout may mix LF
    // and CRLF files.
    lineEndings = LineEnding.PRESERVE

    kotlin {
        ktfmt("0.64").kotlinlangStyle()
    }
    kotlinGradle {
        ktfmt("0.64").kotlinlangStyle()
    }
    java {
        googleJavaFormat("1.28.0").aosp()
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(8)
    // javac 21 reports release 8 as obsolete; the floor is deliberate, so keep that notice out of
    // the log.
    options.compilerArgs.add("-Xlint:-options")
}

listOf(configurations.testCompileClasspath, configurations.testRuntimeClasspath).forEach { classpath
    ->
    classpath.configure {
        attributes.attribute(TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE, 21)
    }
}

tasks.test {
    useJUnitPlatform()
    jvmArgs(
        "--add-opens",
        "java.base/java.util=ALL-UNNAMED",
        "--add-opens",
        "java.base/java.lang=ALL-UNNAMED",
    )
}

tasks.jar {
    manifest {
        attributes(
            "Implementation-Title" to "pay-pal-server-sdk-sdk",
            "Implementation-Version" to project.version,
            "Automatic-Module-Name" to "com.paypalserversdk",
        )
    }
}

publishing {
    repositories {
        maven {
            name = "LocalDirectory"
            url = uri(layout.buildDirectory.dir("local-maven-repo"))
        }
    }
}

mavenPublishing {
    // Uploads through the Central Portal. Credentials are the Portal user token, read from the
    // Gradle properties mavenCentralUsername / mavenCentralPassword
    // (ORG_GRADLE_PROJECT_mavenCentralUsername / ...Password in CI).
    publishToMavenCentral()

    // Central rejects unsigned files, a local publish does not need them: sign only when a key was
    // supplied through signingInMemoryKey (the ASCII-armoured private key) and
    // signingInMemoryKeyPassword.
    if (!providers.gradleProperty("signingInMemoryKey").orNull.isNullOrBlank()) {
        signAllPublications()
    }

    coordinates(group.toString(), "pay-pal-server-sdk-sdk", version.toString())

    configure(
        KotlinJvm(
            javadocJar = JavadocJar.Dokka("dokkaGeneratePublicationJavadoc"),
            sourcesJar = SourcesJar.Sources(),
        )
    )

    pom {
        name.set("PayPal Server SDK SDK")
        description.set("The official Java library for the PayPal Server SDK API")
        licenses {
            license {
                name.set("MIT")
                url.set("https://opensource.org/licenses/MIT")
            }
        }
    }
}
