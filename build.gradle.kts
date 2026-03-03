import net.ltgt.gradle.errorprone.errorprone

plugins {
	java
	id("org.springframework.boot") version "3.5.11"
	id("io.spring.dependency-management") version "1.1.7"
	id("net.ltgt.errorprone") version "3.1.0"

}

group = "com.lynas"
version = "0.0.1-SNAPSHOT"
description = "Demo project for Spring Boot"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-web")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	// JSpecify annotations (compile-time only)
	compileOnly("org.jspecify:jspecify:1.0.0")

	// Error Prone + NullAway for strict null checking
	errorprone("com.google.errorprone:error_prone_core:2.27.1")
	errorprone("com.uber.nullaway:nullaway:0.10.21")
}

tasks.withType<JavaCompile>().configureEach {
	options.errorprone {
		check("NullAway", net.ltgt.gradle.errorprone.CheckSeverity.ERROR)
		option("NullAway:AnnotatedPackages", "com.lynas.jspecify")
	}
	options.compilerArgs.addAll(
		listOf(
			"-Xlint:all",
		)
	)
}

tasks.withType<Test> {
	useJUnitPlatform()
}
