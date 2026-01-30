package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from production-ready Spring Boot service";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
