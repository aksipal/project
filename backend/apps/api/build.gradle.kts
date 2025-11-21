plugins {
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

dependencies {
    // Spring Boot Application
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    
    // Development
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    
    // Modules
    implementation(project(":modules:common"))
    implementation(project(":modules:identity"))
    implementation(project(":modules:blockchain"))
    
    // Database
    runtimeOnly(libs.postgresql)
    implementation(libs.flyway.core)
    implementation(libs.flyway.database.postgresql)
    
    // Security & JWT
    implementation(libs.bundles.jwt)
    
    // Documentation
    implementation(libs.springdoc.openapi.starter.webmvc.ui)
    
    // Testing
    testImplementation(libs.bundles.test)
    testImplementation(libs.testcontainers.junit.jupiter)
    testImplementation(libs.testcontainers.postgresql)
}

tasks.named<org.springframework.boot.gradle.tasks.bundling.BootJar>("bootJar") {
    archiveFileName.set("api.jar")
}

tasks.named<org.gradle.jvm.tasks.Jar>("jar") {
    enabled = false
}

