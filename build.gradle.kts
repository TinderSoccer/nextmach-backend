import org.gradle.jvm.toolchain.JavaLanguageVersion

plugins {
    id("org.springframework.boot") version "3.2.4"
    java
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

dependencies {
    val bootVersion = "3.2.4"
    implementation("org.springframework.boot:spring-boot-starter-web:$bootVersion")
    implementation("org.springframework.boot:spring-boot-starter-validation:$bootVersion")
    implementation("org.springframework.boot:spring-boot-starter-data-mongodb:$bootVersion")
    implementation("org.springframework.boot:spring-boot-starter-security:$bootVersion") // Add Spring Security
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.3.0")
    implementation("org.springframework.security:spring-security-crypto:6.2.4")

    testImplementation("org.springframework.boot:spring-boot-starter-test:$bootVersion")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
