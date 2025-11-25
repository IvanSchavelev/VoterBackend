plugins {
	kotlin("jvm") version "1.9.25"
	kotlin("plugin.spring") version "1.9.25"
	war
	id("org.springframework.boot") version "3.5.6"
	id("io.spring.dependency-management") version "1.1.7"
	kotlin("plugin.jpa") version "1.9.25"
    //id("io.ktor.plugin") version "2.3.11"
}

group = "com.voter"
version = "0.0.1-SNAPSHOT"
description = "Voter project for Spring Boot"
//val ktor_version = "2.3.11"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(17)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-security")

    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-validation")

    implementation("org.springframework.boot:spring-boot-starter-web")
    //implementation("org.springframework.boot:spring-boot-starter-tomcat")

    implementation("org.springframework.security:spring-security-config")

	implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
	implementation("org.jetbrains.kotlin:kotlin-reflect")
    /*implementation("org.springdoc:springdoc-openapi-data-rest:2.8.13")
    implementation("org.springdoc:springdoc-openapi-ui:2.8.13")
    implementation("org.springdoc:springdoc-openapi-kotlin:2.8.13")*/
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    //implementation("org.springdoc:springdoc-openapi-starter-webmvc-api:2.8.13")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.13")
    /*implementation("io.springfox:springfox-swagger2:2.9.2")
    implementation("io.springfox:springfox-swagger-ui:3.0.0")
    implementation("io.springfox:springfox-boot-starter:3.0.0")*/

    implementation("org.slf4j:slf4j-api")
    //implementation("org.slf4j:slf4j-simple")
    //exclude("org.springframework.boot:spring-boot-starter-logging")

    //implementation("io.jsonwebtoken:jjwt:0.9.1")
    implementation("io.jsonwebtoken:jjwt-api:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.11.5")
    developmentOnly("org.springframework.boot:spring-boot-devtools")
	//runtimeOnly("com.h2database:h2")
	runtimeOnly("org.postgresql:postgresql")
	providedRuntime("org.springframework.boot:spring-boot-starter-tomcat")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testImplementation("org.springframework.security:spring-security-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict")
	}
}

allOpen {
	annotation("jakarta.persistence.Entity")
	annotation("jakarta.persistence.MappedSuperclass")
	annotation("jakarta.persistence.Embeddable")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
