@file:Suppress("UnstableApiUsage")

import org.beryx.runtime.JPackageTask


plugins {
    java
    alias(libs.plugins.jacoco)
    alias(libs.plugins.application)
    alias(libs.plugins.springBoot)
    alias(libs.plugins.springDependencyManagement)
    alias(libs.plugins.javaFx)
    alias(libs.plugins.beryx)
    alias(libs.plugins.maven.publish)
    alias(libs.plugins.generate.localization.provider)
    alias(libs.plugins.lombok)
}

group = "org.nevertouchgrass"
version = "1.0.1"

application {
    mainClass.set("org.nevertouchgrass.protocol.ProtocolApplication")
}

repositories {
    mavenLocal()
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

val mockitoAgent = configurations.create("mockitoAgent")

dependencies {
    implementation(libs.bundles.spring)
    implementation(libs.logging)
    implementation(libs.log4j.core)
    implementation(libs.jacksonXml)
    implementation(libs.jacksonTypes)
    implementation(libs.sqlite)
    implementation(libs.hikari)
    implementation(libs.reactor)
    implementation(libs.richtext)
    implementation(libs.jakarta)
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    testAnnotationProcessor(libs.lombok)
    testImplementation(libs.lombok)
    testImplementation(libs.bundles.testing)
    testImplementation(libs.jakarta)
    mockitoAgent("org.mockito:mockito-core:5.14.0") { isTransitive = false }
}

dependencyManagement {
    imports {
        mavenBom(libs.junitBom.get().toString())
    }
}

tasks {
    test {
        jvmArgs("-javaagent:${mockitoAgent.asPath}")
        jvmArgs("-Xshare:off")
        useJUnitPlatform()
        finalizedBy(jacocoTestCoverageVerification)
    }

    javadoc {
        setDestinationDir(file("${layout.projectDirectory}/docs"))
    }
}

javafx {
    version = "23.0.1"
    modules = listOf("javafx.controls", "javafx.fxml", "javafx.graphics")
}

//jlink {
//    imageZip.set(file("${layout.buildDirectory}/distributions/app-${javafx.platform.classifier}.zip"))
//    options.set(listOf("--strip-debug", "--compress", "2", "--no-header-files", "--no-man-pages"))
//    launcher {
//        name = "Protocol"
//    }
//}

tasks.register<Exec>("runMac") {
    description = "Run the application on Mac"
    group = "application"
    dependsOn(tasks.bootJar)
    workingDir = rootDir
    commandLine(
        "java",
        "--add-opens=java.base/java.lang=ALL-UNNAMED",
        "--add-exports", "javafx.graphics/com.sun.glass.ui=ALL-UNNAMED",
        "-jar",
        "${tasks.bootJar.get().archiveFile.get().asFile}"
    )
}

runtime {
    modules.addAll(
        "java.base",
        "java.compiler",
        "java.datatransfer",
        "java.desktop",
        "java.instrument",
        "java.logging",
        "java.management",
        "java.management.rmi",
        "java.naming",
        "java.net.http",
        "java.prefs",
        "java.rmi",
        "java.scripting",
        "java.se",
        "java.security.jgss",
        "java.security.sasl",
        "java.smartcardio",
        "java.sql",
        "java.sql.rowset",
        "java.transaction.xa",
        "java.xml",
        "java.xml.crypto",
        "javafx.base",
        "javafx.controls",
        "javafx.fxml",
        "javafx.graphics",
        "javafx.media",
        "javafx.swing",
        "javafx.web",
        "jdk.accessibility",
        "jdk.attach",
        "jdk.charsets",
        "jdk.compiler",
        "jdk.crypto.cryptoki",
        "jdk.crypto.ec",
        "jdk.dynalink",
        "jdk.editpad",
        "jdk.graal.compiler",
        "jdk.graal.compiler.management",
        "jdk.hotspot.agent",
        "jdk.httpserver",
        "jdk.incubator.vector",
        "jdk.internal.ed",
        "jdk.internal.jvmstat",
        "jdk.internal.le",
        "jdk.internal.md",
        "jdk.internal.opt",
        "jdk.internal.vm.ci",
        "jdk.jartool",
        "jdk.javadoc",
        "jdk.jcmd",
        "jdk.jconsole",
        "jdk.jdeps",
        "jdk.jdi",
        "jdk.jdwp.agent",
        "jdk.jfr",
        "jdk.jlink",
        "jdk.jpackage",
        "jdk.jshell",
        "jdk.jsobject",
        "jdk.jstatd",
        "jdk.localedata",
        "jdk.management",
        "jdk.management.agent",
        "jdk.management.jfr",
        "jdk.naming.dns",
        "jdk.naming.rmi",
        "jdk.net",
        "jdk.nio.mapmode",
        "jdk.sctp",
        "jdk.security.auth",
        "jdk.security.jgss",
        "jdk.unsupported",
        "jdk.unsupported.desktop",
        "jdk.xml.dom",
        "jdk.zipfs"
    )

    distDir = layout.buildDirectory.dir("install/Protocol-boot").get().asFile

    jpackage {
        installerName = "ProtocolInstaller"
        imageName = "Protocol"
        appVersion = version.toString()
        outputDir = "image"
        mainClass = "org.springframework.boot.loader.launch.JarLauncher"
        mainJar = "Protocol-$version.jar"

        jvmArgs.addAll(
            listOf(
                "--add-exports", "javafx.graphics/com.sun.glass.ui=ALL-UNNAMED",
                "-Dprism.order=sw"
            )
        )
    }
}

tasks.register<JPackageTask>("jpackageMac") {
    group = "build"
    description = "Create a Mac installer"
    jpackageData.apply {
        installerType = "dmg"
        imageOptions = listOf(
            "--icon", "src/main/resources/icons/png/icon.icns"
        )
        application.applicationName = "Protocol"
        installerOptions = listOf(
            "--mac-package-name", "Protocol",
            "--mac-sign",
            "--mac-package-identifier", "org.nevertouchgrass.protocol",
            "--mac-signing-key-user-name", "Developer ID Installer: Never Touch Grass (9F2K3J4L5M)",
            "--icon", "src/main/resources/icons/png/icon.icns",
        )
    }
}


tasks.jre {
//    setDependsOn(listOf<Task>())
//    dependsOn(tasks.startScripts)
}
tasks.jpackageImage {
//    setDependsOn(listOf<Task>())
//    dependsOn(tasks.jre)
    dependsOn(tasks.installBootDist)
    dependsOn(tasks.bootJar)
}

tasks.jpackage {
//    setDependsOn(listOf<Task>())
//    dependsOn(tasks.jre)
//    dependsOn(tasks.jpackageImage)
    dependsOn(tasks.installBootDist)
    dependsOn(tasks.bootJar)
}
tasks.jar {
    enabled = false
}
tasks.installDist {
    enabled = false
}

//tasks.bootJar {
//    dependsOn(tasks.test)
//}
