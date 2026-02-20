plugins {
    `java`
    `java-gradle-plugin`
}

repositories {
    mavenLocal()
    mavenCentral()
}

gradlePlugin {
    plugins {
        create("generateLocalizationProviderInterface") {
            id = "org.nevertouchgrass.protocol.generate-localization-provider"
            implementationClass = "org.nevertouchgrass.protocol.gradle.plugins.GenerateLocalizationProviderInterfacePlugin"
        }
    }
}

dependencies {
    implementation(gradleApi())
    implementation(localGroovy())

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}

