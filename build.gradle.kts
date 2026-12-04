plugins {
  id("uk.gov.justice.hmpps.gradle-spring-boot") version "11.1.2"
  kotlin("plugin.spring") version "2.5.0"
  kotlin("plugin.jpa") version "2.5.0"
}


dependencies {

  implementation("uk.gov.justice.service.hmpps:hmpps-kotlin-spring-boot-starter:3.1.0")

  // Spring boot starters
  implementation("org.springframework.boot:spring-boot-starter-data-jpa")
  implementation("org.springframework.boot:spring-boot-starter-webflux")
  implementation("org.springframework.boot:spring-boot-starter-security")
  implementation("org.springframework.boot:spring-boot-starter-oauth2-resource-server")
  implementation("org.springframework.boot:spring-boot-starter-oauth2-client")
  implementation("org.springframework.boot:spring-boot-starter-flyway")
  implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.1")

  testImplementation("org.springframework.boot:spring-boot-starter-test")
  testImplementation("org.springframework.boot:spring-boot-resttestclient")
  testImplementation("org.springframework.boot:spring-boot-starter-restclient-test")
  testImplementation("org.springframework.boot:spring-boot-starter-test")
  testImplementation("org.json:json:20231013")
  testImplementation("org.objenesis:objenesis:3.6")

  implementation("io.opentelemetry.instrumentation:opentelemetry-instrumentation-annotations:2.34.0")
  implementation("org.springframework.security:spring-security-config")

  runtimeOnly("com.h2database:h2:2.5.252")
  runtimeOnly("org.flywaydb:flyway-database-postgresql")
  runtimeOnly("org.postgresql:postgresql:42.7.15")

  testImplementation("org.springframework.security:spring-security-test")
  testImplementation("com.ninja-squad:springmockk:5.0.1")
  testImplementation("io.jsonwebtoken:jjwt-impl:0.13.0")
  testImplementation("io.jsonwebtoken:jjwt-jackson:0.13.0")
  testImplementation(kotlin("test"))
}

allOpen {
  annotations(
    "jakarta.persistence.Entity",
    "jakarta.persistence.MappedSuperclass",
    "jakarta.persistence.Embeddable",
  )
}

java {
  toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}


configurations {
    implementation { exclude(group = "tomcat-jdbc") }
    testImplementation {
        exclude(group = "org.junit.vintage")
        exclude(group = "org.mozilla:rhino")
        exclude(group = "com.vaadin.external.google", module = "android-json")
    }
}

tasks {
  withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    compilerOptions.jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_25
    compilerOptions.freeCompilerArgs = listOf("-Xjvm-default=all", "-Xemit-jvm-type-annotations")
  }
}
