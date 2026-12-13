import com.vanniktech.maven.publish.DeploymentValidation

plugins {
    `java-library`
    `maven-publish`
    alias(libs.plugins.maven.publish)
    alias(libs.plugins.spotless)
}

group = "com.bedirhanyenilmez"
version = file("version.txt").readText().trim()

repositories {
    mavenCentral()
}

dependencies {
    compileOnly(libs.jetbrains.annotations)
    api(libs.gson)
    api(libs.result4j)
}

spotless {
    java {
        googleJavaFormat(libs.versions.googleJavaFormat.get())
        formatAnnotations()
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(libs.versions.java.get().toInt())
    }
    withSourcesJar()
    withJavadocJar()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            pom {
                name.set("ampapi-java")
                description.set("Java 21 client for the CubeCoders AMP API.")
                url.set("https://github.com/beyenilmez/ampapi-java")
                properties.put("amp.api.spec.version", file("codegen/specs/AMPVersion.txt").readText().trim())
                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://github.com/beyenilmez/ampapi-java/blob/main/LICENSE")
                        distribution.set("repo")
                    }
                }
                developers {
                    developer {
                        id.set("p0t4t0sandwich")
                        name.set("Dylan Sperrer")
                        url.set("https://github.com/p0t4t0sandwich")
                    }
                    developer {
                        id.set("beyenilmez")
                        name.set("Bedirhan Yenilmez")
                        url.set("https://github.com/beyenilmez")
                    }
                }
                scm {
                    url.set("https://github.com/beyenilmez/ampapi-java")
                    connection.set("scm:git:https://github.com/beyenilmez/ampapi-java.git")
                    developerConnection.set("scm:git:ssh://git@github.com/beyenilmez/ampapi-java.git")
                    tag.set("v${project.version}")
                }
                issueManagement {
                    system.set("GitHub Issues")
                    url.set("https://github.com/beyenilmez/ampapi-java/issues")
                }
                ciManagement {
                    system.set("GitHub Actions")
                    url.set("https://github.com/beyenilmez/ampapi-java/actions")
                }
            }
        }
    }
}

mavenPublishing {
    publishToMavenCentral(validateDeployment = DeploymentValidation.PUBLISHED)
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }
}

// Include licenses and attribution in JARs.
tasks.withType<Jar>().configureEach {
    from(listOf("LICENSE", "NOTICE")) {
        into("META-INF")
    }
    from(listOf("third-party-licenses/LICENSE.md", "third-party-licenses/java/LICENSE.txt")) {
        into("META-INF/third-party-licenses")
    }
}
