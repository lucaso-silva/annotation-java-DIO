plugins {
    id("java")
}

group = "org.lucas"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val autoServiceVersion = "1.1.1"

dependencies {
    //The following two dependencies will make the annotation processor easier, we could do without them
    compileOnly("com.google.auto.service:auto-service:$autoServiceVersion")
    annotationProcessor("com.google.auto.service:auto-service:$autoServiceVersion")
    implementation("com.squareup:javapoet:1.13.0")

    compileOnly(project(":annotation"))
    implementation(project(":annotation"))
}
