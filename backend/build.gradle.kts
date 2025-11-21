plugins {
    java
    id("org.springframework.boot") version "3.5.8" apply false
    id("io.spring.dependency-management") version "1.1.7"
    id("org.jetbrains.kotlin.jvm") version "2.1.0" apply false
    id("org.jetbrains.kotlin.plugin.spring") version "2.1.0" apply false
}

allprojects {
    group = "com.example.platform"
    version = "1.0.0-SNAPSHOT"
    
    repositories {
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "java-library")
    apply(plugin = "io.spring.dependency-management")
    
    java {
        toolchain {
            languageVersion = JavaLanguageVersion.of(21)
        }
    }
    
    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
        options.release = 21
    }
    
    tasks.withType<Test> {
        useJUnitPlatform()
    }
    
    dependencyManagement {
        imports {
            mavenBom("org.springframework.boot:spring-boot-dependencies:3.5.8")
        }
    }
    
    dependencies {
        // Lombok
        compileOnly(libs.lombok)
        annotationProcessor(libs.lombok)
        testCompileOnly(libs.lombok)
        testAnnotationProcessor(libs.lombok)
        
        // MapStruct
        compileOnly(libs.mapstruct)
        annotationProcessor(libs.mapstruct.processor)
        
        // Testing
        testImplementation(libs.bundles.test)
    }
}

// Root project doesn't need sources
tasks.register("clean") {
    doLast {
        subprojects.forEach { project ->
            project.tasks.findByName("clean")?.execute()
        }
    }
}

