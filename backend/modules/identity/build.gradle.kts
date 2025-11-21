dependencies {
    api(project(":modules:common"))
    api(libs.spring.boot.starter.data.jpa)
    
    // Database
    runtimeOnly(libs.postgresql)
    
    // MapStruct
    implementation(libs.mapstruct)
    annotationProcessor(libs.mapstruct.processor)
    
    // Testcontainers for integration tests
    testImplementation(libs.testcontainers.junit.jupiter)
    testImplementation(libs.testcontainers.postgresql)
}

