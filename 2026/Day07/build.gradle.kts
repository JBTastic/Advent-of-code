plugins {
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.commons:commons-math3:3.6.1")
}

sourceSets {
    main {
        java {
            setSrcDirs(listOf("."))
            include("solution.java")
        }
    }
}

// Java 25: "void main()" without a class is a final feature, no preview flags needed
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

application {
    mainClass = "solution"
    applicationDefaultJvmArgs = listOf("-ea")
}

tasks.named<JavaExec>("run") {
    workingDir = projectDir
}
