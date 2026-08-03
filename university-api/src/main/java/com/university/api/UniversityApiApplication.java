package com.university.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.university.api.repository") // Forces Spring to scan and register repository beans
@EntityScan(basePackages = "com.university.api.model") // Forces Spring to scan and map database entities
public class UniversityApiApplication {
    public static void main(String[] args) {
        // Starts the entire Spring Boot framework and launches the embedded Tomcat server (default port 8080)
        SpringApplication.run(UniversityApiApplication.class, args);
    }
}
