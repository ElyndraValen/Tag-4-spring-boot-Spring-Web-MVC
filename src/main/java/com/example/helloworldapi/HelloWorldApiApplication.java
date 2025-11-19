package com.example.helloworldapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot Main Application
 * Tag 4: Thymeleaf Forms & MVC-Pattern
 * 
 * @author Elyndra Valen, Java Fleet Systems Consulting
 */
@SpringBootApplication
public class HelloWorldApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(HelloWorldApiApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("✅ Spring Boot Application gestartet!");
        System.out.println("📍 URL: http://localhost:8080/persons");
        System.out.println("==============================================\n");
    }
}
