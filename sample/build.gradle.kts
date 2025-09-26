plugins {
    id("java")
}

group = "org.lucas"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    //We won't download the dependencies, we will only refer from another project
    implementation(project(":annotation"))
    compileOnly(project(":annotation"))
    implementation(project(":processor"))
    annotationProcessor(project(":processor"))
}
