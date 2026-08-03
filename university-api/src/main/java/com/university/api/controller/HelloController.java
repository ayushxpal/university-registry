package com.university.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Maps HTTP GET requests on http://localhost:8080/api/hello to this method
    @GetMapping("/api/hello")
    public String sayHello() {
        return "Hello! Welcome to the University Registry REST API. Day 24 is active!";
    }
}
